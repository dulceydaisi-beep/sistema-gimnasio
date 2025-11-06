package com.example.gimnasio.model;

public class Cliente {
    private String nombre;
    private String disciplina;
    private String nivel;

    public Cliente(String nombre, String disciplina, String nivel) {
        this.nombre = nombre;
        this.disciplina = disciplina;
        this.nivel = nivel;
    }
    public Cliente(){

    }

    public String getNombre() { return nombre; }
    public String getDisciplina() { return disciplina; }
    public String getNivel() { return nivel; }
}
