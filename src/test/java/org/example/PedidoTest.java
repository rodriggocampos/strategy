package org.example;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;

class PedidoTest {
    @Test
    void deveCalcularFreteSedex() {
        Pedido pedido = new Pedido();
        pedido.calcularFreteSedex(10.0f, 100.0f);

        // base 12 + peso 10*8 = 80 + distância 100*0.25 = 25 → total 117
        assertEquals(117.0f, pedido.getCustoFrete());
    }

    @Test
    void deveCalcularFretePac() {
        Pedido pedido = new Pedido();
        pedido.calcularFretePac(10.0f, 100.0f);

        // base 6 + peso 10*4 = 40 + distância 100*0.15 = 15 → total 61
        assertEquals(61.0f, pedido.getCustoFrete());
    }

    @Test
    void deveCalcularFreteMotoboy() {
        Pedido pedido = new Pedido();
        pedido.calcularFreteMotoboy(7.0f, 10.0f);

        // base 10 + distancia 10*1.2 = 12 + excesso de peso (7 - 5)*2 = 4 → total 26
        assertEquals(26.0f, pedido.getCustoFrete());
    }

    @Test
    void deveCalcularFreteRetiradaLoja() {
        Pedido pedido = new Pedido();
        pedido.calcularFreteRetiradaLoja(10.0f, 500.0f);

        assertEquals(0.0f, pedido.getCustoFrete());
    }

    @Test
    void naoDeveCalcularFreteComPesoInvalido() {
        try {
            Pedido pedido = new Pedido();
            pedido.calcularFretePac(-5.0f, 100.0f);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Peso ou distância inválidos", e.getMessage());
        }
    }

    @Test
    void naoDeveCalcularFreteComDistanciaInvalida() {
        try {
            Pedido pedido = new Pedido();
            pedido.calcularFreteSedex(10.0f, -1.0f);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Peso ou distância inválidos", e.getMessage());
        }
    }
}