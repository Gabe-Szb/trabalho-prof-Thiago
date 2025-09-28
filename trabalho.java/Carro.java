// Arquivo: Carro.java

public class Carro {
    // Atributos privados para garantir o encapsulamento
    private String marca;
    private String modelo;
    private int ano;
    private double preco;

    // Construtor: usado para criar um novo objeto Carro
    public Carro(String marca, String modelo, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    // Métodos "get" para acessar os valores dos atributos
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public double getPreco() {
        return preco;
    }

    // Método "toString" para exibir as informações do carro de forma legível
    @Override
    public String toString() {
        // Saída formatada para caber melhor como um sub-tópico no diagrama
        return "Modelo: " + modelo + " | Ano: " + ano + " | Preço: R$ " + String.format("%.2f", preco);
    }
}