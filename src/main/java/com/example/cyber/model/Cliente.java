package com.example.cyber.model;


public class Cliente {

    private int id;
    private String nombre;
    private String telefono;

    public Cliente(String nombre, String telefono) {
        setNombre(nombre);
        setTelefono(telefono);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }

        String limpio = telefono.trim();
        if (limpio.length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos.");
        }

        // Revisamos carácter por carácter que todos sean números
        for (int i = 0; i < limpio.length(); i++) {
            if (!Character.isDigit(limpio.charAt(i))) {
                throw new IllegalArgumentException("El teléfono solo puede contener números, sin espacios ni letras.");
            }
        }

        this.telefono = limpio;
    }

    // Así se muestra el cliente en las listas desplegables
    @Override
    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}