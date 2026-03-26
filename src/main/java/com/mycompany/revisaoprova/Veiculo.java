package com.mycompany.revisaoprova;

public abstract class Veiculo {
    protected String id;
    protected int distancia;
    protected double peso;
    
    private static int contador = 0;

    public Veiculo(int distancia, double peso) {
        this.id = gerarId();
        this.distancia = distancia;
        this.peso = peso;
    }
    
    public abstract double calcularCustoTotal();
    public abstract double calcularCustoBase();
    public abstract double calcularTaxaAdicional();
    
    public void relatorio(double custoBase, double custoTotal, double taxaAdicional){
        System.out.print("\n____________________________________________\n");
        System.out.println("ID: " + id);
        System.out.println("Peso(Kg): " + peso + "Kg");
        System.out.println("Distancia(Km): " + distancia + "Km");
        //System.out.println("Servico adicional: ");//
        System.out.println("Custo base: R$" + custoBase);
        System.out.println("Taxas adicionais: R$" + custoTotal);
        System.out.println("Custo total: R$" + taxaAdicional);
        System.out.print("____________________________________________\n");
    }
    public String gerarId(){
        return id = "E - " + contador++;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
    
}
