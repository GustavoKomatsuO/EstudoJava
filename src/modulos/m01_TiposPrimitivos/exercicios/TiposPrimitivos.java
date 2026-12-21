package modulos.m01_TiposPrimitivos.exercicios;

import java.util.Scanner;

public class TiposPrimitivos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // int, double, float, char, byte, short, long, boolean

        System.out.print("Digite sua idade : ");
        System.out.print("Digite sua idade : ");
        int idade = scanner.nextInt();
        byte idadeByte = scanner.nextByte();

        System.out.println("Digite seu salarioDouble : ");
        System.out.println("Digite seu salarioFloat : ");
        double salarioDouble = scanner.nextDouble();
        float salarioFloat = scanner.nextFloat();

        System.out.println("Digite um numero enorme : ");
        long numeroGrande = scanner.nextLong();

        System.out.println("Ele tem "+idade+" anos em int");
        System.out.println("Ele tem "+idade+" anos em byte");
        System.out.println("Salario é de "+salarioDouble+" em Double");
        System.out.println("Salario é de "+salarioFloat+" em Float");
    }
}
