package org.example;

public class FreteMotoboy implements Frete {
    @Override
    public float calcular(float pesoEmKg, float distanciaEmKm) {
        if (pesoEmKg <= 0 || distanciaEmKm < 0) {
            throw new IllegalArgumentException("Peso ou distância inválidos");
        }
        float base = 10.0f;
        return base + (distanciaEmKm * 1.2f) + Math.max(0, (pesoEmKg - 5.0f)) * 2.0f;
    }
}
