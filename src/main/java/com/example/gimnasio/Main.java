package com.example.gimnasio;

import com.example.gimnasio.facade.GimnasioFacade;
import com.example.gimnasio.model.Cliente;
import com.example.gimnasio.model.ClaseGimnasio;
import com.example.gimnasio.patterns.BasicoStrategy;

public class Main {
    public static void main(String[] args) {

        GimnasioFacade facade = new GimnasioFacade(new BasicoStrategy());

        Cliente c = facade.registrarCliente("Ana", "Yoga", "Principiante");
        ClaseGimnasio clase = facade.crearClase("Yoga", "Principiante", 1000);

        facade.asignarTurno(c, clase);

        System.out.println("Cliente registrado: " + c.getNombre());
        System.out.println("Clase creada: " + clase.getNombre());
        System.out.println("Precio final: $" + facade.calcularPrecioClase(clase));



        System.out.println("Datos guardados en Json");
        //facade.cargarDatos();
        System.out.println("Datos cargados desde Json");

    }
}
