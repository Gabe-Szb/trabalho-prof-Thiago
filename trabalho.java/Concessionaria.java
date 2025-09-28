// Arquivo: Concessionaria.java

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Iterator;

public class Concessionaria {
    // Usamos um Mapa para agrupar carros pela marca (a chave é a Marca, o valor é a Lista de Carros)
    private Map<String, List<Carro>> estoquePorMarca;

    // Construtor: quando criamos uma concessionária, o estoque (mapa) começa vazio
    public Concessionaria() {
        this.estoquePorMarca = new HashMap<>();
    }

    // FUNCIONALIDADE 2 (LÓGICA): Adicionar um carro ao estoque, já agrupando por marca
    public void adicionarCarro(Carro carro) {
        String marca = carro.getMarca();
        // Se a marca ainda não existe no mapa, criamos uma nova lista para ela
        if (!estoquePorMarca.containsKey(marca)) {
            estoquePorMarca.put(marca, new ArrayList<>());
        }
        // Adiciona o carro na lista correspondente à sua marca
        estoquePorMarca.get(marca).add(carro);
        System.out.println("Carro '" + carro.getModelo() + "' adicionado ao estoque da marca " + marca + ".");
    }

    // FUNCIONALIDADE 1 (LÓGICA): Listar todos os carros no formato de diagrama
    public void listarCarros() {
        System.out.println("\n============== DIAGRAMA DE ESTOQUE ==============");
        if (estoquePorMarca.isEmpty()) {
            System.out.println("O estoque está vazio no momento.");
        } else {
            // Percorre cada MARCA (cada "tópico")
            for (String marca : estoquePorMarca.keySet()) {
                System.out.println("\n[ TÓPICO: " + marca.toUpperCase() + " ]");
                List<Carro> carrosDaMarca = estoquePorMarca.get(marca);
                // Percorre cada CARRO dentro daquele tópico
                for (Carro carro : carrosDaMarca) {
                    System.out.println("\t- " + carro.toString());
                }
            }
        }
        System.out.println("================================================");
    }

    // FUNCIONALIDADE 3 (LÓGICA): Vender um carro pelo modelo
    public boolean venderCarro(String modelo) {
        for (List<Carro> listaDeCarros : estoquePorMarca.values()) {
            Iterator<Carro> iterator = listaDeCarros.iterator();
            while (iterator.hasNext()) {
                Carro carro = iterator.next();
                if (carro.getModelo().equalsIgnoreCase(modelo)) {
                    iterator.remove(); // Remove o carro da lista
                    System.out.println("Venda realizada com sucesso! Carro vendido: " + carro.getModelo());
                    return true;
                }
            }
        }
        System.out.println("Erro: Carro com o modelo '" + modelo + "' não encontrado no estoque.");
        return false;
    }

    // FUNCIONALIDADE 4 (LÓGICA): Calcular o valor total do estoque
    public double calcularValorTotalEstoque() {
        double valorTotal = 0.0;
        for (List<Carro> listaDeCarros : estoquePorMarca.values()) {
            for (Carro carro : listaDeCarros) {
                valorTotal += carro.getPreco();
            }
        }
        return valorTotal;
    }

    // FUNCIONALIDADE 5 (LÓGICA): Buscar carros por modelo
    public void buscarCarroPorModelo(String termoDeBusca) {
        System.out.println("\n--- Resultado da Busca por '" + termoDeBusca + "' ---");
        boolean encontrado = false;
        for (String marca : estoquePorMarca.keySet()) {
            for (Carro carro : estoquePorMarca.get(marca)) {
                if (carro.getModelo().toLowerCase().contains(termoDeBusca.toLowerCase())) {
                    if (!encontrado) {
                        System.out.println("\n[ Marca: " + marca.toUpperCase() + " ]");
                    }
                    System.out.println("\t- " + carro.toString());
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum carro encontrado com esse termo de busca.");
        }
        System.out.println("---------------------------------------");
    }
}