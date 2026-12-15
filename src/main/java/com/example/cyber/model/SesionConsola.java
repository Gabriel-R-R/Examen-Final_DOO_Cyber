package com.example.cyber.model;

public class SesionConsola extends Servicio {

    private static final double PRECIO_HORA_CONSOLA = 1500.0;
    private static final double RECARGO_MANDO_ADICIONAL = 500.0;

    private int horas;
    private int controles;

    public SesionConsola(String codigo, String descripcion, Cliente cliente, int horas, int controles) {
        super(codigo, descripcion, cliente);
        setHoras(horas);
        setControles(controles);
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas de uso deben ser mayor que 0.");
        }
        this.horas = horas;
    }

    public int getControles() {
        return controles;
    }

    public void setControles(int controles) {
        if (controles <= 0) {
            throw new IllegalArgumentException("La cantidad de controles debe ser mayor que 0.");
        }
        this.controles = controles;
    }

    @Override
    public String getTipo() {
        return Servicio.TIPO_CONSOLA;
    }

    @Override
    public String getPrefijo() {
        return "CO";
    }

    @Override
    public double calcularCosto() {
        double totalHoras = horas * PRECIO_HORA_CONSOLA;
        int mandosExtra = 0;
        if (controles > 1) {
            mandosExtra = controles - 1;
        }
        double totalMandos = mandosExtra * RECARGO_MANDO_ADICIONAL;
        return totalHoras + totalMandos;
    }
}