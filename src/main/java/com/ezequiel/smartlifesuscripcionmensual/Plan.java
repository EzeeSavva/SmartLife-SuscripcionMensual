package com.ezequiel.smartlifesuscripcionmensual;

public abstract class Plan {
    protected double tarifaBase;

    public Plan(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public abstract double calcularMonto(Cliente cliente);
}


