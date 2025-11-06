package com.example.gimnasio.patterns;

import com.example.gimnasio.model.ClaseGimnasio;

public class BasicoStrategy implements com.example.gimnasio.patterns.StrategyPrecio {

    @Override
    public double calcularPrecio(ClaseGimnasio clase) {
        return clase.getPrecioBase();
    }
}
