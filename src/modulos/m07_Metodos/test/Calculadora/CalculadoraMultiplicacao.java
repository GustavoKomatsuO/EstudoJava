package modulos.m07_Metodos.test.Calculadora;

import modulos.m07_Metodos.model.Calculadora;

import java.util.Scanner;

public class CalculadoraMultiplicacao {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o num: ");
        int num1 = scanner.nextInt();

        calculadora.multiplica(num1);

    }
}
