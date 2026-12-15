package com.example.cyber.model;


public class Impresion extends Servicio {

    private static final double TARIFA_PAGINA = 50;
    private static final double RECARGO_COLOR = 100;

    private int paginas;
    private boolean aColor;

    public Impresion(String codigo, String descripcion, Cliente cliente, int paginas, boolean aColor) {
        super(codigo, descripcion, cliente);
        setPaginas(paginas);
        setAColor(aColor);
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas < 1 || paginas > 500) {
            throw new IllegalArgumentException("Las páginas deben estar entre 1 y 500.");
        }
        this.paginas = paginas;
    }

    public boolean isAColor() {
        return aColor;
    }

    public void setAColor(boolean aColor) {
        this.aColor = aColor;
    }

    @Override
    public double calcularCosto() {
        double tarifa = TARIFA_PAGINA;
        if (aColor) {
            tarifa = tarifa + RECARGO_COLOR;
        }
        return paginas * tarifa;
    }

    @Override
    public String getTipo() {
        return TIPO_IMPRESION;
    }

    @Override
    public String getPrefijo() {
        return "IM";
    }
}