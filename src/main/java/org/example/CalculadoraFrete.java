package org.example;

public class CalculadoraFrete {

    private float pesoEmKg;
    private float distanciaEmKm;

    public CalculadoraFrete(float pesoEmKg, float distanciaEmKm) {
        this.pesoEmKg = pesoEmKg;
        this.distanciaEmKm = distanciaEmKm;
    }

    public float calcular(Frete frete) {
        return frete.calcular(pesoEmKg, distanciaEmKm);
    }
}
