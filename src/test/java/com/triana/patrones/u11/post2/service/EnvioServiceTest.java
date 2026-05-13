package com.triana.patrones.u11.post2.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.triana.patrones.u11.post2.model.Pedido;

class EnvioServiceTest {

    private EnvioService service;

    @BeforeEach
    void setUp() {
        Map<String, EstrategiaEnvio> estrategias = new HashMap<>();
        estrategias.put("ESTANDAR", new EnvioEstandar());
        estrategias.put("EXPRESS", new EnvioExpress());
        estrategias.put("MISMO_DIA", new EnvioMismoDia());
        service = new EnvioService(estrategias);
    }

    @Test
    void calcularEnvio_estandar_conTotalAlto_debeSerGratis() {
        Pedido p = new Pedido();
        p.setTotal(60.0);
        assertEquals(0.0, service.calcularEnvio(p, "ESTANDAR"), 0.001);
    }

    @Test
    void calcularEnvio_estandar_conTotalBajo_debeCobrar() {
        Pedido p = new Pedido();
        p.setTotal(40.0);
        assertEquals(5.99, service.calcularEnvio(p, "ESTANDAR"), 0.001);
    }

    @Test
    void calcularEnvio_tipoDesconocido_lanzaException() {
        Pedido p = new Pedido();
        assertThrows(IllegalArgumentException.class, () -> service.calcularEnvio(p, "DESCONOCIDO"));
    }
}
