package com.example.cyber.dao;

import com.example.cyber.model.Cliente;
import com.example.cyber.model.Impresion;
import com.example.cyber.model.Servicio;
import com.example.cyber.model.SesionConsola;
import com.example.cyber.model.SesionPC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAOMySQL implements ServicioDAO {

    private static final int ID_TIPO_PC = 1;
    private static final int ID_TIPO_CONSOLA = 2;
    private static final int ID_TIPO_IMPRESION = 3;

    @Override
    public List<Servicio> listarTodos() throws SQLException {
        List<Servicio> lista = new ArrayList<>();

        String sql = "SELECT s.id, s.codigo, s.descripcion, s.estado, s.tipo_id, "
                + "c.id AS cliente_id, c.nombre AS cliente_nombre, c.telefono AS cliente_telefono, "
                + "pc.horas AS pc_horas, pc.perfil AS pc_perfil, "
                + "co.horas AS co_horas, co.controles AS co_controles, "
                + "im.paginas AS im_paginas, im.a_color AS im_color "
                + "FROM servicio s "
                + "JOIN cliente c ON s.cliente_id = c.id "
                + "LEFT JOIN sesion_pc pc ON s.id = pc.servicio_id "
                + "LEFT JOIN sesion_consola co ON s.id = co.servicio_id "
                + "LEFT JOIN impresion im ON s.id = im.servicio_id "
                + "ORDER BY s.id DESC";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("cliente_nombre"),
                        rs.getString("cliente_telefono")
                );
                cliente.setId(rs.getInt("cliente_id"));

                int tipoId = rs.getInt("tipo_id");
                String codigo = rs.getString("codigo");
                String descripcion = rs.getString("descripcion");

                Servicio servicio = null;

                if (tipoId == ID_TIPO_PC) {
                    servicio = new SesionPC(
                            codigo, descripcion, cliente,
                            rs.getInt("pc_horas"),
                            rs.getString("pc_perfil")
                    );
                } else if (tipoId == ID_TIPO_CONSOLA) {
                    servicio = new SesionConsola(
                            codigo, descripcion, cliente,
                            rs.getInt("co_horas"),
                            rs.getInt("co_controles")
                    );
                } else if (tipoId == ID_TIPO_IMPRESION) {
                    servicio = new Impresion(
                            codigo, descripcion, cliente,
                            rs.getInt("im_paginas"),
                            rs.getBoolean("im_color")
                    );
                }

                if (servicio != null) {
                    servicio.setId(rs.getInt("id"));
                    servicio.setEstado(rs.getString("estado"));
                    lista.add(servicio);
                }
            }
        }
        return lista;
    }

    @Override
    public boolean existeCodigo(String codigo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM servicio WHERE codigo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    @Override
    public void guardar(Servicio servicio) throws SQLException {
        int tipoId = obtenerTipoId(servicio);
        String sqlPadre = "INSERT INTO servicio (codigo, descripcion, estado, tipo_id, cliente_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sqlPadre, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, servicio.getCodigo());
            ps.setString(2, servicio.getDescripcion());
            ps.setString(3, servicio.getEstado());
            ps.setInt(4, tipoId);
            ps.setInt(5, servicio.getCliente().getId());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    servicio.setId(keys.getInt(1));
                }
            }

            guardarDetalleHija(conn, servicio);
        }
    }

    @Override
    public void actualizar(Servicio servicio) throws SQLException {
        String sqlPadre = "UPDATE servicio SET descripcion = ?, estado = ?, cliente_id = ? WHERE id = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sqlPadre)) {

            ps.setString(1, servicio.getDescripcion());
            ps.setString(2, servicio.getEstado());
            ps.setInt(3, servicio.getCliente().getId());
            ps.setInt(4, servicio.getId());
            ps.executeUpdate();

            actualizarDetalleHija(conn, servicio);
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        try (Connection conn = ConexionBD.conectar()) {
            ejecutarDelete(conn, "DELETE FROM sesion_pc WHERE servicio_id = ?", id);
            ejecutarDelete(conn, "DELETE FROM sesion_consola WHERE servicio_id = ?", id);
            ejecutarDelete(conn, "DELETE FROM impresion WHERE servicio_id = ?", id);
            ejecutarDelete(conn, "DELETE FROM servicio WHERE id = ?", id);
        }
    }

    private int obtenerTipoId(Servicio servicio) {
        if (servicio instanceof SesionPC) {
            return ID_TIPO_PC;
        } else if (servicio instanceof SesionConsola) {
            return ID_TIPO_CONSOLA;
        } else {
            return ID_TIPO_IMPRESION;
        }
    }

    private void guardarDetalleHija(Connection conn, Servicio servicio) throws SQLException {
        if (servicio instanceof SesionPC) {
            SesionPC pc = (SesionPC) servicio;
            String sql = "INSERT INTO sesion_pc (servicio_id, horas, perfil) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, pc.getId());
                ps.setInt(2, pc.getHoras());
                ps.setString(3, pc.getPerfil());
                ps.executeUpdate();
            }
        } else if (servicio instanceof SesionConsola) {
            SesionConsola consola = (SesionConsola) servicio;
            String sql = "INSERT INTO sesion_consola (servicio_id, horas, controles) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, consola.getId());
                ps.setInt(2, consola.getHoras());
                ps.setInt(3, consola.getControles());
                ps.executeUpdate();
            }
        } else if (servicio instanceof Impresion) {
            Impresion imp = (Impresion) servicio;
            String sql = "INSERT INTO impresion (servicio_id, paginas, a_color) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, imp.getId());
                ps.setInt(2, imp.getPaginas());
                ps.setBoolean(3, imp.isAColor());
                ps.executeUpdate();
            }
        }
    }

    private void actualizarDetalleHija(Connection conn, Servicio servicio) throws SQLException {
        if (servicio instanceof SesionPC) {
            SesionPC pc = (SesionPC) servicio;
            String sql = "UPDATE sesion_pc SET horas = ?, perfil = ? WHERE servicio_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, pc.getHoras());
                ps.setString(2, pc.getPerfil());
                ps.setInt(3, pc.getId());
                ps.executeUpdate();
            }
        } else if (servicio instanceof SesionConsola) {
            SesionConsola consola = (SesionConsola) servicio;
            String sql = "UPDATE sesion_consola SET horas = ?, controles = ? WHERE servicio_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, consola.getHoras());
                ps.setInt(2, consola.getControles());
                ps.setInt(3, consola.getId());
                ps.executeUpdate();
            }
        } else if (servicio instanceof Impresion) {
            Impresion imp = (Impresion) servicio;
            String sql = "UPDATE impresion SET paginas = ?, a_color = ? WHERE servicio_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, imp.getPaginas());
                ps.setBoolean(2, imp.isAColor());
                ps.setInt(3, imp.getId());
                ps.executeUpdate();
            }
        }
    }

    private void ejecutarDelete(Connection conn, String sql, int id) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}