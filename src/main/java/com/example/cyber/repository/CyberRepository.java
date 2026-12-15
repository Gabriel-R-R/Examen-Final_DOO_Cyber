package com.example.cyber.repository;

import com.example.cyber.dao.ClienteDAO;
import com.example.cyber.dao.ClienteDAOMySQL;
import com.example.cyber.dao.ServicioDAO;
import com.example.cyber.dao.ServicioDAOMySQL;
import com.example.cyber.model.Cliente;
import com.example.cyber.model.Servicio;

import java.sql.SQLException;
import java.util.List;


public class CyberRepository {

    private final ClienteDAO clienteDAO;
    private final ServicioDAO servicioDAO;

    public CyberRepository() {
        this.clienteDAO = new ClienteDAOMySQL();
        this.servicioDAO = new ServicioDAOMySQL();
    }

    public List<Cliente> listarClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }

    public void guardarCliente(Cliente cliente) throws SQLException {
        clienteDAO.guardar(cliente);
    }

    public List<Servicio> listarServicios() throws SQLException {
        return servicioDAO.listarTodos();
    }

    public void guardarServicio(Servicio servicio) throws SQLException {
        if (servicioDAO.existeCodigo(servicio.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un servicio con el código " + servicio.getCodigo());
        }
        servicioDAO.guardar(servicio);
    }

    public void actualizarServicio(Servicio servicio) throws SQLException {
        servicioDAO.actualizar(servicio);
    }

    public void eliminarServicio(int id) throws SQLException {
        servicioDAO.eliminar(id);
    }
}