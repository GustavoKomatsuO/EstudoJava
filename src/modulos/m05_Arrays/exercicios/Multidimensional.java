package modulos.m05_Arrays.exercicios;

import java.util.Scanner;

public class Multidimensional {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [][] arrays = new int[3][2];

        arrays[0][0] = 2;
        arrays[0][1] = 4;

        arrays[1][0] = 3;
        arrays[1][1] = 5;

        System.out.print("Digite o num do espaço 0 do array 2 : ");
        arrays[2][0] = scanner.nextInt();

        System.out.print("Digite o num do espaço 1 do array 2 : ");
        arrays[2][1] = scanner.nextInt();

        for (int i = 0; i < arrays.length; i++) {
            System.out.printf("array[%d] =",i);
            for (int j = 0; j < arrays[i].length; j++) {
                System.out.printf(" %d ", arrays[i][j]);
            }
            System.out.println("");
        }
    }
}
