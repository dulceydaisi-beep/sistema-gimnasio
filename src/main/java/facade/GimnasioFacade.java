package com.example.gimnasio.facade;

import com.example.gimnasio.factory.ClaseGimnasioFactory;
import com.example.gimnasio.model.Cliente;
import com.example.gimnasio.model.ClaseGimnasio;
import com.example.gimnasio.model.Turno;
import com.example.gimnasio.patterns.StrategyPrecio;
import com.example.gimnasio.repo.DataStoreSingleton;

import java.time.LocalDateTime;
import com.google.gson.Gson;
import  com.google.gson.reflect.TypeToken;

public class GimnasioFacade {

    private DataStoreSingleton store;
    private ClaseGimnasioFactory factory;
    private StrategyPrecio strategy;

    public GimnasioFacade(StrategyPrecio strategy) {
        this.store = DataStoreSingleton.getInstancia();
        this.factory = new ClaseGimnasioFactory();
        this.strategy = strategy;
    }

    public Cliente registrarCliente(String nombre, String disciplina, String nivel) {
        Cliente cliente = new Cliente(nombre, disciplina, nivel);
        store.getClientesRepo().guardar(cliente);
        return cliente;
    }

    public ClaseGimnasio crearClase(String nombre, String nivel, double precioBase) {
        ClaseGimnasio clase = factory.crearClase(nombre, nivel, precioBase);
        store.getClasesRepo().guardar(clase);
        return clase;
    }

    public Turno asignarTurno(Cliente cliente, ClaseGimnasio clase) {
        Turno turno = new Turno(cliente, clase, LocalDateTime.now());
        store.getTurnosRepo().guardar(turno);
        return turno;
    }

    public double calcularPrecioClase(ClaseGimnasio clase) {
        return strategy.calcularPrecio(clase);
    }
}
