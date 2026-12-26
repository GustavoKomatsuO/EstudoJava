package modulos.m05_Arrays;

public class ArrayMultidimensional {
    public static void main(String[] args) {
        // São "arrays de arrays"
        int[][] dias = new int[3][1];
        dias [0][0] = 31;
        dias [1][0] = 28;
        dias [2][0] = 30;

        //Mês = i
        for (int i = 0; i < dias.length; i++) {
            //Dia = j
            for (int j = 0; j < dias[i].length; j++) {
                System.out.printf("Mes[%d] = %d\n",i,dias[i][j]);
            }
        }

    }
}
