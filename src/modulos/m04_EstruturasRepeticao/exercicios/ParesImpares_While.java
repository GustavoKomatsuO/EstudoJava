package modulos.m04_EstruturasRepeticao.exercicios;

import java.util.Scanner;

public class ParesImpares_While {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro num : ");
        int PrimeiroNum = scanner.nextInt();

        System.out.print("Digite o ultimo num : ");
        int UltimoNum = scanner.nextInt();
        while(PrimeiroNum < UltimoNum){
            ++PrimeiroNum;
            if (PrimeiroNum % 2 == 0){
                System.out.printf("Pares : %d\n",PrimeiroNum);
            }
            else {
                System.out.printf("Impar : %d\n",PrimeiroNum);
            }
        }
    }
}
