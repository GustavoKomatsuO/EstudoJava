package modulos.m06_Classes.exercicios.test;

import modulos.m06_Classes.exercicios.model.Carro;

public class Carro02 {
    public static void main(String[] args) {
        Carro carro02 = new Carro();

        carro02.nome = "Opalazao Bruto";
        carro02.modelo = "Gran Luxo";
        carro02.ano = 1972;

        System.out.println("Carro02: ");
        System.out.printf("Nome: %s\nModelo: %s\nAno: %d", carro02.nome, carro02.modelo, carro02.ano);
    }
}
