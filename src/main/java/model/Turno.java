package com.example.gimnasio.model;

import java.time.LocalDateTime;

public class Turno {
    private Cliente cliente;
    private ClaseGimnasio clase;
    private LocalDateTime fechaHora;

    public Turno(Cliente cliente, ClaseGimnasio clase, LocalDateTime fechaHora) {
        this.cliente = cliente;
        this.clase = clase;
        this.fechaHora = fechaHora;
    }
    public Turno (){

    }

    public Cliente getCliente() { return cliente; }
    public ClaseGimnasio getClase() { return clase; }
    public LocalDateTime getFechaHora() { return fechaHora; }
}
