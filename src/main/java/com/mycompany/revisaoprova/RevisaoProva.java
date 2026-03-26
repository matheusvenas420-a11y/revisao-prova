package com.mycompany.revisaoprova;

import java.util.ArrayList;
import java.util.Scanner;

public class RevisaoProva {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Veiculo> lista = new ArrayList<>();
        boolean sair = false;
        while(!sair){
            System.out.print("\n____________________________________________\n");
            System.out.println("1 - Add entrega.");
            System.out.println("2 - Remover entrega.");
            System.out.println("3 - Listar entregas.");
            System.out.println("4 - Sair.");
            System.out.print("> ");
            int opcao = sc.nextInt();
            sc.nextLine();
            System.out.print("\n___________________________________________________________________________\n");
            switch(opcao){
                case 1:
                    System.out.println("Digite o tipo da entrega(1 - Economica / 2 - Expressa / 3 - Refrigerada)");
                    System.out.print("> ");
                    int opcaoTipo = sc.nextInt();
                    sc.nextLine();
                    switch(opcaoTipo){
                        case 1:
                            System.out.println("Digite a Distancia da entrega(em KM): ");
                            System.out.print("> ");
                            int distancia = sc.nextInt();
                            sc.nextLine();
                            System.out.println("Digite o Peso da carga(em KG): ");
                            System.out.print("> ");
                            double peso = sc.nextDouble();
                            sc.nextLine();
                            Economica economica = new Economica(distancia, peso);
                            System.out.println("Gostaria de adicionar Seguro na entrega por R$ 20,00?(1 - Sim / 2 - Nao)");
                            System.out.print("> ");
                            int opcaoSeguro = sc.nextInt();
                            sc.nextLine();
                            if(opcaoSeguro == 1){
                                economica.ativarSeguro();
                            }
                            System.out.println("Gostaria de torna sua entrega Prioritaria por R$ 50,00?( - Sim / 2 - Nao)");
                            System.out.print("> ");
                            int opcaoPrioridade = sc.nextInt();
                            sc.nextLine();
                            if(opcaoPrioridade == 1){
                                economica.ativarPrioridade();
                            }
                            lista.add(economica);
                            break;
                            
                        case 2:
                            System.out.println("Digite a Distancia da entrega(em KM): ");
                            System.out.print("> ");
                            int distanciaExpressa = sc.nextInt();
                            sc.nextLine();
                            System.out.println("Digite o Peso da carga(em KG): ");
                            System.out.print("> ");
                            double pesoExpressa = sc.nextDouble();
                            sc.nextLine();
                            Expressa expressa = new Expressa(distanciaExpressa, pesoExpressa);
                            System.out.println("Gostaria de adicionar Seguro na entrega por R$ 20,00?(1 - Sim / 2 - Nao)");
                            System.out.print("> ");
                            int opcaoSeguroExpressa = sc.nextInt();
                            sc.nextLine();
                            if(opcaoSeguroExpressa == 1){
                                expressa.ativarSeguro();
                            }
                            System.out.println("Gostaria de torna sua entrega Prioritaria por R$ 50,00?( - Sim / 2 - Nao)");
                            System.out.print("> ");
                            int opcaoPrioridadeExpressa = sc.nextInt();
                            sc.nextLine();
                            if(opcaoPrioridadeExpressa == 1){
                                expressa.ativarPrioridade();
                            }
                            lista.add(expressa);
                            break;
                            
                        case 3:
                            System.out.println("Digite a Distancia da entrega(em KM): ");
                            System.out.print("> ");
                            int distanciaRefrigerada = sc.nextInt();
                            sc.nextLine();
                            System.out.println("Digite o Peso da carga(em KG): ");
                            System.out.print("> ");
                            double pesoRefrigerada = sc.nextDouble();
                            sc.nextLine();
                            Refrigerada refrigerada = new Refrigerada(distanciaRefrigerada, pesoRefrigerada);
                            System.out.println("Gostaria de adicionar Seguro na entrega por R$ 20,00?(1 - Sim / 2 - Nao)");
                            System.out.print("> ");
                            int opcaoSeguroRefrigerada = sc.nextInt();
                            sc.nextLine();
                            if(opcaoSeguroRefrigerada == 1){
                                refrigerada.ativarSeguro();
                            }
                            System.out.println("Gostaria de torna sua entrega Prioritaria por R$ 50,00?( - Sim / 2 - Nao)");
                            System.out.print("> ");
                            int opcaoPrioridadeRefrigerada = sc.nextInt();
                            sc.nextLine();
                            if(opcaoPrioridadeRefrigerada == 1){
                                refrigerada.ativarPrioridade();
                            }
                            lista.add(refrigerada);
                            break;
                    }            
                    break;
                case 2:
                    System.out.println("Digite o ID da entrega a qual deseja deletar: ");
                    System.out.print("> ");
                    String idDelete = sc.nextLine();
                    for (int i = 0; i < lista.size(); i++) {
                        if(lista.get(i).getId().equals(idDelete)){
                            lista.remove(i);
                            System.out.println("Removido com sucessor!");
                        }else{
                            System.out.println("ID digitado nao encontrado!");
                            break;
                        }
                    }
                    break;
                case 3:
                    if(lista.isEmpty()){
                        System.out.println("Nao existem entregas!");
                        break;
                    }
                    System.out.println("Desejar filtrar por tipo de entrega?(1 - Sim / 2 - Nao)");
                    System.out.print("> ");
                    int opcaoCase3 = sc.nextInt();
                    sc.nextLine();
                    if(opcaoCase3 == 1){
                        System.out.println("Digite o tipo da entrega(1 - Economica / 2 - Expressa / 3 - Refrigerada)");
                        System.out.print("> ");
                        int opcaoTipoCase3 = sc.nextInt();
                        sc.nextLine();
                        String tipoNome = null;
                        switch(opcaoTipoCase3){
                            case 1:
                                tipoNome = "Economica";
                                break;
                            case 2:
                                tipoNome = "Expressa";
                                break;
                            case 3:
                                tipoNome = "Refrigerada";
                                break;
                            default:
                                System.out.println("Invalido!");
                        }
                        for (int i = 0; i < lista.size(); i++) {
                            if(lista.get(i).getClass().getSimpleName().equals(tipoNome)){
                                lista.get(i).relatorio(lista.get(i).calcularCustoBase(), lista.get(i).calcularTaxaAdicional(), lista.get(i).calcularCustoTotal());
                            }else{
                                System.out.println("Nao ha registros de entregas nessa classe!");
                            }
                        }
                    }else if(opcaoCase3 == 2){
                        for (int i = 0; i < lista.size(); i++) {
                            lista.get(i).relatorio(lista.get(i).calcularCustoBase(), lista.get(i).calcularTaxaAdicional(), lista.get(i).calcularCustoTotal());
                        }
                    }else{
                        System.out.println("Opcao invalida!");
                        break;
                    }
                    break;
                case 4:
                    sair = true;
                    break;
                default:
                    System.out.println("Opcao invalida!!!!");
            }
        }
    }
}
