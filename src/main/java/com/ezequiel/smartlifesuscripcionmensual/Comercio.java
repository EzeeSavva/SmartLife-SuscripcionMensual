package com.ezequiel.smartlifesuscripcionmensual;

public class Comercio extends Plan {
    private double adicionalPorDispositivo;

    public Comercio(double tarifaBase, double adicionalPorDispositivo) {
        super(tarifaBase);
        this.adicionalPorDispositivo = adicionalPorDispositivo;
    }

    @Override
    public double calcularMonto(Cliente cliente) {

        return this.tarifaBase + (this.adicionalPorDispositivo * cliente.getCantidadDispositivos());
    }
}
