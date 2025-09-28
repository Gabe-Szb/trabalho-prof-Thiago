// Arquivo: Main.java

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Concessionaria minhaLoja = new Concessionaria();

        // Adicionando alguns carros de exemplo para o estoque inicial
        minhaLoja.adicionarCarro(new Carro("Fiat", "Mobi", 2023, 68000.00));
        minhaLoja.adicionarCarro(new Carro("Hyundai", "HB20", 2022, 75000.00));
        minhaLoja.adicionarCarro(new Carro("Chevrolet", "Onix", 2024, 82000.00));
        minhaLoja.adicionarCarro(new Carro("Chevrolet", "Onix Plus", 2024, 90000.00));

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n====== Menu da Concessionária ======");
            System.out.println("1. Listar carros (Diagrama de Estoque)");
            System.out.println("2. Adicionar novo carro ao estoque");
            System.out.println("3. Vender um carro");
            System.out.println("4. Consultar valor total do estoque");
            System.out.println("5. Buscar carro por modelo");
            System.out.println("0. Sair do sistema");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida! Por favor, digite um número.");
                opcao = -1;
                continue;
            }

            switch (opcao) {
                case 1:
                    minhaLoja.listarCarros();
                    break;
                case 2:
                    System.out.print("Digite a marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Digite o modelo: ");
                    String modelo = scanner.nextLine();
                    System.out.print("Digite o ano: ");
                    int ano = Integer.parseInt(scanner.nextLine());
                    System.out.print("Digite o preço: ");
                    double preco = Double.parseDouble(scanner.nextLine());
                    
                    Carro novoCarro = new Carro(marca, modelo, ano, preco);
                    minhaLoja.adicionarCarro(novoCarro);
                    break;
                case 3:
                    System.out.println("Abaixo está a lista de carros disponíveis.");
                    minhaLoja.listarCarros();
                    System.out.print("\nDigite o MODELO do carro que deseja vender: ");
                    String modeloVenda = scanner.nextLine();
                    minhaLoja.venderCarro(modeloVenda);
                    break;
                case 4:
                    double valorTotal = minhaLoja.calcularValorTotalEstoque();
                    System.out.println("\n-----------------------------------------");
                    System.out.printf("O valor total de todos os carros em estoque é: R$ %.2f%n", valorTotal);
                    System.out.println("-----------------------------------------");
                    break;
                case 5:
                    System.out.print("Digite o modelo ou parte do modelo que deseja buscar: ");
                    String termoBusca = scanner.nextLine();
                    minhaLoja.buscarCarroPorModelo(termoBusca);
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }

        scanner.close();
    }
}