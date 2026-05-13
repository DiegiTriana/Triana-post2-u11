package com.triana.patrones.u11.post2.service;

import org.springframework.stereotype.Component;
import com.triana.patrones.u11.post2.model.Pedido;

@Component("ESTANDAR")
public class EnvioEstandar implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getTotal() > 50 ? 0.0 : 5.99;
    }
}
