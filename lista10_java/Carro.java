package lista10_java;

public class Carro {
    String marca;
    String modelo;
    String cor;
    String placa;

    public Carro(String marca, String modelo, String cor, String placa) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.placa = placa;
    }

    public void ligar() {
        System.out.println("O carro foi ligado.");
    }

    public void acelerar() {
        System.out.println("O carro está acelerando.");
    }

    public void frear() {
        System.out.println("O carro está freando.");
    }

    public void estacionar() {
        System.out.println("O carro foi estacionado.");
    }
}
