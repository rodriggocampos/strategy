package org.example;

public class FreteSedex implements Frete {
    @Override
    public float calcular(float pesoEmKg, float distanciaEmKm) {
        if (pesoEmKg <= 0 || distanciaEmKm < 0) {
            throw new IllegalArgumentException("Peso ou distância inválidos");
        }
        float base = 12.0f;
        return base + (pesoEmKg * 8.0f) + (distanciaEmKm * 0.25f);
    }
}

