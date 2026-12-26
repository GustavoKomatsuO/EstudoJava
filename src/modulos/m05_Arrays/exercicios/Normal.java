package modulos.m05_Arrays.exercicios;

public class Normal {
    public static void main(String[] args) {
        int[] arrayNormal = new int[3];

        arrayNormal[0] = 1;
        arrayNormal[1] = 2;
        arrayNormal[2] = 3;

        for (int i = 0; i < arrayNormal.length; i++) {
            System.out.printf("Array[%d] = %d\n",i,arrayNormal[i]);
        }

        for (int numArray : arrayNormal){
            System.out.println("\n"+numArray);
        }
    }
}
