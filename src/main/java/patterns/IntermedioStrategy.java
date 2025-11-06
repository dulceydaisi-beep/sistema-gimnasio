package com.example.gimnasio.patterns;

import com.example.gimnasio.model.ClaseGimnasio;

public class IntermedioStrategy implements StrategyPrecio {

    @Override
    public double calcularPrecio(ClaseGimnasio clase) {
        return clase.getPrecioBase() * 1.10;
    }
}
