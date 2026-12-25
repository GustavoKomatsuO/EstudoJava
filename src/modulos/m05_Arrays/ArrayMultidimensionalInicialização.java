package modulos.m05_Arrays;

public class ArrayMultidimensionalInicialização {
    public static void main(String[] args) {
        int [][] arrayArray = new int[3][];

        //definir a quantidade de espaço em cada um dos arrays e o valor de cada um dos espaços em memoria
        arrayArray [0] = new int[3];
        arrayArray [0][1] = 5;

        arrayArray [1] = new int[4];
        arrayArray [1][1] = 5;
        arrayArray [1][2] = 5;

        arrayArray [2] = new int[5];
        arrayArray [2][2] = 5;

        for (int i = 0; i < arrayArray.length; i++) {
            System.out.println("\n-----");
            for (int j = 0; j < arrayArray[i].length; j++) {
                System.out.print(arrayArray[i][j]);
            }
        }
    }
}
