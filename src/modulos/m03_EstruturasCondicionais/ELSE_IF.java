package modulos.m03_EstruturasCondicionais;

import java.util.Scanner;

public class ELSE_IF {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua idade : ");
        int idade = scanner.nextInt();

        if (idade < 13){
            System.out.println("Criança");
        }
        else if (idade >= 13 && idade < 18){
            System.out.println("Adolecente");
        }
        else{
            System.out.println("Adulto");
        }
    }
}
