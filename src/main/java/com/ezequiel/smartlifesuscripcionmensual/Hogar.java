package com.ezequiel.smartlifesuscripcionmensual;

public class Hogar extends Plan {
    public Hogar(double tarifaBase) {
        super(tarifaBase);
    }

    @Override
    public double calcularMonto(Cliente cliente) {
        return this.tarifaBase;
    }
}
