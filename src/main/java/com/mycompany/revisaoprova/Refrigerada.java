package com.mycompany.revisaoprova;

public class Refrigerada extends Veiculo {
    private boolean seguro = false;
    private boolean prioridade = false;

    public Refrigerada(int distancia, double peso) {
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
         if(peso > 5){
            return tarifa + (distancia * 4) + 25;
        }else{
            return tarifa + (distancia * 4) + 10;
        }
    }

    @Override
    public double calcularCustoBase() {
     if(peso > 5){
            return (distancia * 4) + 25;
        }else{
            return (distancia * 4) + 10;
        }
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