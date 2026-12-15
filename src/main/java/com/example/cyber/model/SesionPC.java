package com.example.cyber.model;

public class SesionPC extends Servicio {

    public static final String PERFIL_ESTANDAR = "Estándar";
    public static final String PERFIL_GAMER = "Gamer";

    private static final double PRECIO_HORA_NORMAL = 1000.0;
    private static final double PRECIO_HORA_GAMER = 2500.0;

    private int horas;
    private String perfil;

    public SesionPC(String codigo, String descripcion, Cliente cliente, int horas, String perfil) {
        super(codigo, descripcion, cliente);
        setHoras(horas);
        setPerfil(perfil);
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

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        if (perfil == null || perfil.trim().isEmpty()) {
            this.perfil = PERFIL_ESTANDAR;
        } else {
            this.perfil = perfil.trim();
        }
    }

    @Override
    public String getTipo() {
        return Servicio.TIPO_PC;
    }

    @Override
    public String getPrefijo() {
        return "PC";
    }

    @Override
    public double calcularCosto() {
        double precioHora = PRECIO_HORA_NORMAL;
        if (PERFIL_GAMER.equalsIgnoreCase(perfil)) {
            precioHora = PRECIO_HORA_GAMER;
        }
        return horas * precioHora;
    }
}