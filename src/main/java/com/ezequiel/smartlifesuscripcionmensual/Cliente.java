package com.ezequiel.smartlifesuscripcionmensual;

public class Cliente {
    private Plan plan;
    private int cantidadDispositivos;

    public Cliente(Plan plan) {
        this.plan = plan;
    }
    public void agregarDispositivos(int cantidad) {
        this.cantidadDispositivos += cantidad;
    }

    public int getCantidadDispositivos() {
        return this.cantidadDispositivos;
    }

    public Plan getPlan() {
        return this.plan;
    }
}

