package modulos.m06_Classes.exercicios.test;

import modulos.m06_Classes.exercicios.model.Carro;

public class Carro01 {
    public static void main(String[] args) {
        Carro carro01 = new Carro();

        carro01.nome = "Fusca zero bala";
        carro01.modelo = "Fuscão 1600 / Bizorrão";
        carro01.ano = 1970;

        System.out.println("Carro01: ");
        System.out.printf("Nome: %s\nModelo: %s\nAno: %d",carro01.nome,carro01.modelo,carro01.ano);
    }
}
