package modulos.m06_Classes.exercicios.test;

import modulos.m06_Classes.exercicios.model.Carro;

public class Carros {
    public static void main(String[] args) {
        //Cada um Referenciando a um espaço de memoria,
        //no caso o objeto carro01 ta ocupando um espaço em memoria separado do outro objeto02
        Carro carro01 = new Carro();
        Carro carro02 = new Carro();

        carro01.nome = "Fusca zero bala";
        carro01.modelo = "Fuscão 1600 / Bizorrão";
        carro01.ano = 1970;

        carro02.nome = "Opalazao Bruto";
        carro02.modelo = "Gran Luxo";
        carro02.ano = 1972;

        System.out.println("\nCarro01: ");
        System.out.printf("Nome: %s\nModelo: %s\nAno: %d\n",carro01.nome,carro01.modelo,carro01.ano);
        System.out.println("--------------------");
        System.out.println("Carro02: ");
        System.out.printf("Nome: %s\nModelo: %s\nAno: %d", carro02.nome, carro02.modelo, carro02.ano);
    }
}
