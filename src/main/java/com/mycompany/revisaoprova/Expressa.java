package com.mycompany.revisaoprova;

public class Expressa extends Veiculo {
    private boolean seguro = false;
    private boolean prioridade = false;

    public Expressa(int distancia, double peso) {
        super(distancia, peso);
    }

    public void ativarSeguro(){
        this.seguro = true;
    }
    public void ativarPrioridade(){
        this.prioridade = true;
    }
    
    @Override
    public double calcularCustoTotal() {
        double tarifa = 0;
        if(seguro){
            tarifa += 20;
        }
        if(prioridade){
            tarifa += 50;
        }
        return tarifa +(distancia *3) + 20;
    }

    @Override
    public double calcularCustoBase() {
        return (distancia * 3) + 20;
    }

    @Override
    public double calcularTaxaAdicional() {
        double taxa = 0;
        if(seguro){
            taxa += 20;
        }
        if(prioridade){
            taxa += 50;
        }
        return taxa;
    }
}
