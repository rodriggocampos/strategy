package org.example;

public class FretePac implements Frete {
    @Override
    public float calcular(float pesoEmKg, float distanciaEmKm) {
        if (pesoEmKg <= 0 || distanciaEmKm < 0) {
            throw new IllegalArgumentException("Peso ou distância inválidos");
        }
        float base = 6.0f;
        return base + (pesoEmKg * 4.0f) + (distanciaEmKm * 0.15f);
    }
}
