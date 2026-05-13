package com.triana.patrones.u11.post2.model;

public class Pedido {
    private double total;

    public Pedido() {}

    public Pedido(double total) {
        this.total = total;
    }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
