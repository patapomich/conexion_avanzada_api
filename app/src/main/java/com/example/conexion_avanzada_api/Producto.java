package com.example.conexion_avanzada_api;

public class Producto {
    private int idProductos;
    private int idEmpresa;
    private String producto1;
    private double precio;
    private String unidadMedida;
    private String categoria;

    public Producto(){}

    public Producto(int idProductos, int idEmpresa, String producto1, double precio, String unidadMedida, String categoria) {
        this.idProductos = idProductos;
        this.idEmpresa = idEmpresa;
        this.producto1 = producto1;
        this.precio = precio;
        this.unidadMedida = unidadMedida;
        this.categoria = categoria;
    }

    public int getIdProductos() {
        return idProductos;
    }

    public void setIdProductos(int idProductos) {
        this.idProductos = idProductos;
    }

    public int getIdEmpresa() {
        return idEmpresa;
    }

    public void setIdEmpresa(int idEmpresa) {
        this.idEmpresa = idEmpresa;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getProducto1() {
        return producto1;
    }

    public void setProducto1(String producto1) {
        this.producto1 = producto1;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
