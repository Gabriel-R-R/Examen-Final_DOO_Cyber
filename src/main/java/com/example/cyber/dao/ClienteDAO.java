package com.example.cyber.dao;

import com.example.cyber.model.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    List<Cliente> listarTodos() throws SQLException;

    void guardar(Cliente cliente) throws SQLException;
}