package com.triana.patrones.u11.post2.service;

import com.triana.patrones.u11.post2.model.Pedido;

public interface EstrategiaEnvio {
    double calcularCosto(Pedido pedido);
}
