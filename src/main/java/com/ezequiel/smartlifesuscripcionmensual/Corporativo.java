package com.ezequiel.smartlifesuscripcionmensual;

public class Corporativo extends Plan {
    private double porcentajeDescuento;

    public Corporativo(double tarifaBase, double porcentajeDescuento) {
        super(tarifaBase);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double calcularMonto(Cliente cliente) {
        double descuento = this.tarifaBase * this.porcentajeDescuento;
        return this.tarifaBase - descuento;
    }
}
