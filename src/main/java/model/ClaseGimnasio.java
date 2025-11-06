package com.example.gimnasio.model;

public abstract class ClaseGimnasio {

    protected String nombre;
    protected String nivel;
    protected double precioBase;
    protected String tipo; // ✅ FALTABA ESTA LINEA

    public ClaseGimnasio(String nombre, String nivel, double precioBase, String tipo) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.precioBase = precioBase;
        this.tipo = tipo; // ✅ AHORA EXISTE
    }

    public String getNombre() { return nombre; }
    public String getNivel() { return nivel; }
    public double getPrecioBase() { return precioBase; }
    public String getTipo() { return tipo; } // ✅ AGREGAMOS GETTER
}
