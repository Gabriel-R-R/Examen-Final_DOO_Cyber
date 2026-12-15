package com.example.cyber.Controller;

import com.example.cyber.HelloApplication;
import com.example.cyber.model.Servicio;
import com.example.cyber.repository.CyberRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MainController {

    private static final String FILTRO_TODOS = "Todos";

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroTipo;

    @FXML private TableView<Servicio> tablaServicios;
    @FXML private TableColumn<Servicio, String> colCodigo;
    @FXML private TableColumn<Servicio, String> colTipo;
    @FXML private TableColumn<Servicio, String> colCliente;
    @FXML private TableColumn<Servicio, String> colCosto;

    @FXML private Button btnNuevo;
    @FXML private Button btnEditar;
    @FXML private Button btnEliminar;

    @FXML private Label lblMensaje;

    private final CyberRepository repository = new CyberRepository();
    private final List<Servicio> todosLosServicios = new ArrayList<>();
    private final ObservableList<Servicio> serviciosFiltrados = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        cmbFiltroTipo.setItems(FXCollections.observableArrayList(
                FILTRO_TODOS, Servicio.TIPO_PC, Servicio.TIPO_CONSOLA, Servicio.TIPO_IMPRESION));
        cmbFiltroTipo.setValue(FILTRO_TODOS);

        configurarTabla();
        cargarDesdeBD();
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipo()));
        colCliente.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCliente().getNombre()));
        colCosto.setCellValueFactory(d -> new SimpleStringProperty("$" + (int) d.getValue().calcularCosto()));

        tablaServicios.setItems(serviciosFiltrados);
    }

    public void cargarDesdeBD() {
        try {
            todosLosServicios.clear();
            todosLosServicios.addAll(repository.listarServicios());
            aplicarFiltros();
        } catch (SQLException e) {
            mostrarMensaje("Error al conectar con la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onFiltrar() {
        aplicarFiltros();
    }

    private void aplicarFiltros() {
        String texto = "";
        if (txtBuscar.getText() != null) {
            texto = txtBuscar.getText().trim().toLowerCase();
        }
        String tipoSeleccionado = cmbFiltroTipo.getValue();

        serviciosFiltrados.clear();

        for (Servicio s : todosLosServicios) {
            boolean coincideTipo = FILTRO_TODOS.equals(tipoSeleccionado)
                    || s.getTipo().equals(tipoSeleccionado);

            boolean coincideTexto = texto.isEmpty()
                    || s.getCodigo().toLowerCase().contains(texto)
                    || s.getCliente().getNombre().toLowerCase().contains(texto)
                    || s.getDescripcion().toLowerCase().contains(texto);

            if (coincideTipo && coincideTexto) {
                serviciosFiltrados.add(s);
            }
        }

        mostrarMensaje("Mostrando " + serviciosFiltrados.size() + " de " + todosLosServicios.size() + " servicios.");
    }

    @FXML
    private void onNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        Servicio seleccionado = tablaServicios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un servicio de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(Servicio servicioEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("servicio-form.fxml"));
            Scene scene = new Scene(loader.load());

            ServicioFormController controller = loader.getController();
            controller.inicializarDatos(repository, servicioEditar);

            Stage stage = new Stage();
            if (servicioEditar == null) {
                stage.setTitle("Nuevo servicio");
            } else {
                stage.setTitle("Editar servicio");
            }
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.showAndWait();

            if (controller.isGuardado()) {
                cargarDesdeBD();
                if (servicioEditar == null) {
                    mostrarMensaje("Servicio registrado correctamente.");
                } else {
                    mostrarMensaje("Servicio actualizado correctamente.");
                }
            }
        } catch (IOException e) {
            mostrarMensaje("No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Servicio seleccionado = tablaServicios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Selecciona un servicio de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar el servicio " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Cliente: " + seleccionado.getCliente().getNombre());

        if (confirmacion.showAndWait().get() == ButtonType.OK) {
            try {
                repository.eliminarServicio(seleccionado.getId());
                cargarDesdeBD();
                mostrarMensaje("Servicio " + seleccionado.getCodigo() + " eliminado.");
            } catch (SQLException e) {
                mostrarMensaje("Error al eliminar: " + e.getMessage());
            }
        }
    }

    private void mostrarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}