package com.mycompany.revisaoprova;

public class Economica extends Veiculo{
    private boolean seguro = false;
    private boolean prioridade = false;

    public Economica(int distancia, double peso) {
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
        if(peso > 10){
            return (distancia * 2.5) + tarifa;
        }else{
            return (distancia * 2.5) + tarifa;
        }
    }
    
    @Override
    public double calcularCustoBase() {
          if(peso > 10){
            return (distancia * 2.5);
        }else{
            return (distancia * 2.5);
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
