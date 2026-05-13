package com.triana.patrones.u11.post2.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.triana.patrones.u11.post2.model.Cliente;

class CreditoServiceTest {

    private CreditoService service;

    @BeforeEach
    void setUp() {
        service = new CreditoService();
    }

    @Test
    void aprobarCredito_clienteNulo_debeRechazar() {
        assertEquals("RECHAZADO", service.aprobarCredito(null, 1000));
    }

    @Test
    void aprobarCredito_clienteInactivo_debeRechazar() {
        Cliente c = new Cliente(false, 700, 5000);
        assertEquals("RECHAZADO", service.aprobarCredito(c, 1000));
    }

    @Test
    void aprobarCredito_valido_debeAprobar() {
        Cliente c = new Cliente(true, 700, 5000);
        assertEquals("APROBADO", service.aprobarCredito(c, 1000));
    }
}
