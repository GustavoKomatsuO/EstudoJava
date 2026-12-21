package modulos.m01_TiposPrimitivos.exercicios;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nome : ");
        String nome = scanner.nextLine();

        System.out.println("Endereco : ");
        String endereco = scanner.nextLine();

        System.out.println("salario : ");
        double salario = scanner.nextDouble();
        scanner.nextLine();

        System.out.println("data : ");
        String data = scanner.nextLine();

        System.out.println("Eu "+nome+", morando no endereço "+endereco+" confirmo que recebi o salario de "+salario+" na data "+ data);

    }
}
