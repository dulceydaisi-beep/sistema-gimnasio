package com.example.gimnasio.factory;

import com.example.gimnasio.model.ClaseGimnasio;
import com.example.gimnasio.model.ClaseGimnasioYoga;
import com.example.gimnasio.model.ClaseGimnasioMusculacion;
import com.example.gimnasio.model.ClaseGimnasioSpinning;

public class ClaseGimnasioFactory {

    public ClaseGimnasio crearClase(String tipo, String nivel, double precioBase) {
        switch (tipo.toLowerCase()) {
            case "yoga":
                return new ClaseGimnasioYoga(nivel, precioBase);
            case "spinning":
                return new ClaseGimnasioSpinning(nivel, precioBase);
            case "musculacion":
                return new ClaseGimnasioMusculacion(nivel, precioBase);
            default:
                throw new IllegalArgumentException("Tipo no válido: " + tipo);
        }
    }

    // ✅ Método para reconstruir desde JSON
    public ClaseGimnasio reconstruirClase(String tipo, String nivel, double precioBase) {
        return crearClase(tipo, nivel, precioBase);
    }
}
