package com.triana.patrones.u11.post2.service;

import org.springframework.stereotype.Component;
import com.triana.patrones.u11.post2.model.Pedido;

@Component("EXPRESS")
public class EnvioExpress implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Pedido pedido) {
        return 12.99;
    }
}
