package com.triana.patrones.u11.post2.service;

import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.triana.patrones.u11.post2.model.Pedido;

@Service
public class EnvioService {
    private final Map<String, EstrategiaEnvio> estrategias;

    public EnvioService(Map<String, EstrategiaEnvio> estrategias) {
        this.estrategias = estrategias;
    }

    public double calcularEnvio(Pedido pedido, String tipo) {
        return Optional.ofNullable(estrategias.get(tipo))
            .orElseThrow(() -> new IllegalArgumentException("Tipo de envio desconocido: " + tipo))
            .calcularCosto(pedido);
    }
}
