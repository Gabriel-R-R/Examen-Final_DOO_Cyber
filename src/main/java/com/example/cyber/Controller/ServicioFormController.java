package com.example.cyber.Controller;
import com.example.cyber.model.SesionConsola;
import com.example.cyber.model.SesionPC;
import com.example.cyber.model.Cliente;
import com.example.cyber.model.Impresion;
import com.example.cyber.model.Servicio;
import com.example.cyber.model.SesionConsola;
import com.example.cyber.repository.CyberRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;

public class ServicioFormController {

    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;

    @FXML private ComboBox<Cliente> cmbCliente;
    @FXML private CheckBox chkNuevoCliente;
    @FXML private VBox boxNuevoCliente;
    @FXML private TextField txtClienteNombre;
    @FXML private TextField txtClienteTelefono;

    @FXML private VBox boxPC;
    @FXML private TextField txtHorasPC;
    @FXML private ComboBox<String> cmbPerfilPC;

    @FXML private VBox boxConsola;
    @FXML private TextField txtHorasConsola;
    @FXML private TextField txtControles;

    @FXML private VBox boxImpresion;
    @FXML private TextField txtPaginas;
    @FXML private CheckBox chkAColor;

    @FXML private Label lblError;

    private CyberRepository repository;
    private Servicio servicioEditar;
    private boolean guardado = false;

    @FXML
    private void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList(
                Servicio.TIPO_PC, Servicio.TIPO_CONSOLA, Servicio.TIPO_IMPRESION));
        cmbTipo.setValue(Servicio.TIPO_PC);

        cmbPerfilPC.setItems(FXCollections.observableArrayList("Estándar", "Gamer"));
        cmbPerfilPC.setValue("Estándar");

        actualizarPanelesPorTipo();
        onToggleNuevoCliente();
    }

    public void inicializarDatos(CyberRepository repository, Servicio servicioEditar) {
        this.repository = repository;
        this.servicioEditar = servicioEditar;

        cargarClientes();

        if (servicioEditar != null) {
            lblTitulo.setText("Editar servicio");
            cargarDatosParaEdicion(servicioEditar);
        } else {
            lblTitulo.setText("Nuevo servicio");
        }
    }

    private void cargarClientes() {
        try {
            cmbCliente.setItems(FXCollections.observableArrayList(repository.listarClientes()));
            if (!cmbCliente.getItems().isEmpty()) {
                cmbCliente.setValue(cmbCliente.getItems().get(0));
            } else {
                chkNuevoCliente.setSelected(true);
                onToggleNuevoCliente();
            }
        } catch (SQLException e) {
            lblError.setText("Error al cargar clientes: " + e.getMessage());
        }
    }

    private void cargarDatosParaEdicion(Servicio s) {
        cmbTipo.setValue(s.getTipo());
        cmbTipo.setDisable(true);

        txtCodigo.setText(s.getCodigo());
        txtCodigo.setDisable(true);

        for (Cliente c : cmbCliente.getItems()) {
            if (c.getId() == s.getCliente().getId()) {
                cmbCliente.setValue(c);
                break;
            }
        }

        actualizarPanelesPorTipo();

        if (s instanceof SesionPC) {
            SesionPC pc = (SesionPC) s;
            txtHorasPC.setText(String.valueOf(pc.getHoras()));
            cmbPerfilPC.setValue(pc.getPerfil());
        } else if (s instanceof SesionConsola) {
            SesionConsola consola = (SesionConsola) s;
            txtHorasConsola.setText(String.valueOf(consola.getHoras()));
            txtControles.setText(String.valueOf(consola.getControles()));
        } else if (s instanceof Impresion) {
            Impresion imp = (Impresion) s;
            txtPaginas.setText(String.valueOf(imp.getPaginas()));
            chkAColor.setSelected(imp.isAColor());
        }
    }

    @FXML
    private void onCambiarTipo() {
        actualizarPanelesPorTipo();
    }

    private void actualizarPanelesPorTipo() {
        String tipo = cmbTipo.getValue();
        boolean esPC = Servicio.TIPO_PC.equals(tipo);
        boolean esConsola = Servicio.TIPO_CONSOLA.equals(tipo);
        boolean esImpresion = Servicio.TIPO_IMPRESION.equals(tipo);

        mostrarSeccion(boxPC, esPC);
        mostrarSeccion(boxConsola, esConsola);
        mostrarSeccion(boxImpresion, esImpresion);
    }

    @FXML
    private void onToggleNuevoCliente() {
        boolean nuevo = chkNuevoCliente.isSelected();
        cmbCliente.setDisable(nuevo);
        mostrarSeccion(boxNuevoCliente, nuevo);
    }

    private void mostrarSeccion(VBox caja, boolean visible) {
        caja.setVisible(visible);
        caja.setManaged(visible);
    }

    @FXML
    private void onGuardar() {
        lblError.setText("");

        try {
            Cliente cliente;
            if (chkNuevoCliente.isSelected()) {
                cliente = new Cliente(txtClienteNombre.getText().trim(), txtClienteTelefono.getText().trim());
                repository.guardarCliente(cliente);
            } else {
                cliente = cmbCliente.getValue();
                if (cliente == null) {
                    lblError.setText("Debes seleccionar un cliente o registrar uno nuevo.");
                    return;
                }
            }

            String tipo = cmbTipo.getValue();
            String codigo = txtCodigo.getText().trim();
            String descripcion = tipo;

            Servicio servicio;
            if (Servicio.TIPO_PC.equals(tipo)) {
                int horas = Integer.parseInt(txtHorasPC.getText().trim());
                servicio = new SesionPC(codigo, descripcion, cliente, horas, cmbPerfilPC.getValue());
            } else if (Servicio.TIPO_CONSOLA.equals(tipo)) {
                int horas = Integer.parseInt(txtHorasConsola.getText().trim());
                int controles = Integer.parseInt(txtControles.getText().trim());
                servicio = new SesionConsola(codigo, descripcion, cliente, horas, controles);
            } else {
                int paginas = Integer.parseInt(txtPaginas.getText().trim());
                servicio = new Impresion(codigo, descripcion, cliente, paginas, chkAColor.isSelected());
            }

            if (servicioEditar == null) {
                servicio.setEstado("Pendiente");
                repository.guardarServicio(servicio);
            } else {
                servicio.setId(servicioEditar.getId());
                servicio.setEstado(servicioEditar.getEstado());
                repository.actualizarServicio(servicio);
            }

            guardado = true;
            cerrarVentana();

        } catch (NumberFormatException e) {
            lblError.setText("Horas, controles y páginas deben ser números enteros.");
        } catch (IllegalArgumentException e) {
            lblError.setText(e.getMessage());
        } catch (SQLException e) {
            lblError.setText("Error en la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    public boolean isGuardado() {
        return guardado;
    }
}