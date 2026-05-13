package com.triana.patrones.u11.post2.service;

import org.springframework.stereotype.Service;
import com.triana.patrones.u11.post2.model.Cliente;

@Service
public class CreditoService {

    public String aprobarCredito(Cliente c, double monto) {
        if (c == null) return "RECHAZADO";
        if (!c.isActivo()) return "RECHAZADO";
        if (c.getScore() < 600) return "RECHAZADO";
        if (monto <= 0) return "RECHAZADO";
        if (monto > c.getLimiteCredito()) return "RECHAZADO";
        return "APROBADO";
    }
}
