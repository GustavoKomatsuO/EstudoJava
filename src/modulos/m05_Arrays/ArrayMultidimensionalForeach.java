package modulos.m05_Arrays;

public class ArrayMultidimensionalForeach {
    public static void main(String[] args) {
        int[][] dias = new int[3][1];
        dias [0][0] = 31;
        dias [1][0] = 28;
        dias [2][0] = 30;

        for (int[] mes : dias){
            for (int dia : mes) {
                System.out.println(dia);
            }
        }
    }
}
