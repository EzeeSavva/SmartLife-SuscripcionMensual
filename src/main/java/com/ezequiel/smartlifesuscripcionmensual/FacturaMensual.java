package com.ezequiel.smartlifesuscripcionmensual;

public class FacturaMensual {
    private Cliente cliente;

    public FacturaMensual(Cliente cliente) {
        this.cliente = cliente;
    }

    public double calcularMonto() {
        Plan planDelCliente = this.cliente.getPlan();
        return planDelCliente.calcularMonto(this.cliente);
    }
}