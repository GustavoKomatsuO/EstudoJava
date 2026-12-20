package modulos._1_TiposPrimitivos;

import java.util.Scanner;

public class TiposPrimitivos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // int, double, float, char, byte, short, long, boolean

        System.out.print("Digite sua idade : ");
        int idade = scanner.nextInt();

        System.out.println("Ele tem "+idade+" anos");
    }
}
