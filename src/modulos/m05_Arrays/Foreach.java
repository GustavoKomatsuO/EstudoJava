package modulos.m05_Arrays;

public class Foreach {
    public static void main(String[] args) {
        //assim inicializa já com os valores e o tamanhho
        int [] numeros = {1,2,3,4,5};

        for (int i = 0; i < numeros.length; i++) {
            System.out.printf("numeros[%d] : %d\n",i,numeros[i]);
        }

        //Com Foreach não da para encontrar o indice dos numeros (Posição de cada array)
        System.out.println("\nForeach : ");
        for (int num : numeros){
            System.out.print(num+ " ");
        }
    }
}
