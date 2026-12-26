package modulos.m07_Metodos.test.Calculadora;

import modulos.m07_Metodos.model.Calculadora;

import java.util.Scanner;

public class CalculadoraDivisao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        System.out.print("Digite o num: ");
        double num01 = scanner.nextDouble();

        double result = calculadora.dividir(num01);
        System.out.println(result);
    }
}
