package org.example;

public class Pedido {

    private float custoFrete;

    public float getCustoFrete() {
        return custoFrete;
    }

    public void calcularFreteSedex(float peso, float distancia) {
        CalculadoraFrete calc = new CalculadoraFrete(peso, distancia);
        this.custoFrete = calc.calcular(new FreteSedex());
    }

    public void calcularFretePac(float peso, float distancia) {
        CalculadoraFrete calc = new CalculadoraFrete(peso, distancia);
        this.custoFrete = calc.calcular(new FretePac());
    }

    public void calcularFreteMotoboy(float peso, float distancia) {
        CalculadoraFrete calc = new CalculadoraFrete(peso, distancia);
        this.custoFrete = calc.calcular(new FreteMotoboy());
    }

    public void calcularFreteRetiradaLoja(float peso, float distancia) {
        CalculadoraFrete calc = new CalculadoraFrete(peso, distancia);
        this.custoFrete = calc.calcular(new FreteRetiradaLoja());
    }
}
