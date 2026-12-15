package com.example.cyber.dao;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {
        try (Connection conn = ConexionBD.conectar()) {
            System.out.println("Conexión exitosa a la base de datos cyber");
        } catch (SQLException e) {
            System.out.println("No se pudo conectar: " + e.getMessage());
        }
    }
}