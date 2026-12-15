package com.example.cyber.model;


public abstract class Servicio {

    // Tipos de servicio (se usan en la tabla y en el filtro)
    public static final String TIPO_PC = "Sesión PC";
    public static final String TIPO_CONSOLA = "Sesión Consola";
    public static final String TIPO_IMPRESION = "Impresión";

    // Estados, en orden. El primero es el de un servicio recién registrado
    public static final String ESTADO_PENDIENTE = "Pendiente";
    public static final String ESTADO_EN_PROCESO = "En proceso";
    public static final String ESTADO_TERMINADO = "Terminado";
    public static final String ESTADO_PAGADO = "Pagado";

    private int id;
    private String codigo;
    private String descripcion;
    private String estado;
    private Cliente cliente;

    public Servicio(String codigo, String descripcion, Cliente cliente) {
        setCodigo(codigo);
        setDescripcion(descripcion);
        setCliente(cliente);
        this.estado = ESTADO_PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código no puede estar vacío.");
        }
        // El formato es: letras del tipo, un guion y 3 números (ej: PC-101)
        if (!codigo.trim().matches(getPrefijo() + "-\\d{3}")) {
            throw new IllegalArgumentException("El código debe tener el formato "
                    + getPrefijo() + "-101 (letras, guion y 3 números).");
        }
        this.codigo = codigo.trim();
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        // Solo se acepta uno de los cuatro estados de la lista
        if (estado == null
                || (!estado.equals(ESTADO_PENDIENTE)
                && !estado.equals(ESTADO_EN_PROCESO)
                && !estado.equals(ESTADO_TERMINADO)
                && !estado.equals(ESTADO_PAGADO))) {
            throw new IllegalArgumentException("El estado debe ser Pendiente, En proceso, Terminado o Pagado.");
        }
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente.");
        }
        this.cliente = cliente;
    }


    public abstract double calcularCosto();


    public abstract String getTipo();


    public abstract String getPrefijo();
}