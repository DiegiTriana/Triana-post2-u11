package com.triana.patrones.u11.post2.service;

import org.springframework.stereotype.Component;
import com.triana.patrones.u11.post2.model.Pedido;

@Component("MISMO_DIA")
public class EnvioMismoDia implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Pedido pedido) {
        return 24.99;
    }
}
