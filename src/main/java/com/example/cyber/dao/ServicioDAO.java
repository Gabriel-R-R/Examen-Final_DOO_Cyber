package com.example.cyber.dao;

import com.example.cyber.model.Servicio;
import java.sql.SQLException;
import java.util.List;

public interface ServicioDAO {

    List<Servicio> listarTodos() throws SQLException;

    boolean existeCodigo(String codigo) throws SQLException;

    void guardar(Servicio servicio) throws SQLException;

    void actualizar(Servicio servicio) throws SQLException;

    void eliminar(int id) throws SQLException;
}