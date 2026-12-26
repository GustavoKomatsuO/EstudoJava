package modulos.m05_Arrays;

public class Array {
    public static void main(String[] args) {

        //Array é de tipo reference
        //Instanciando
        int [] idades = new int[3];

        idades[0] = 1;
        idades[1] = 2;
        idades[2] = 3;


        System.out.println(idades[2]);

        //Aula 33 foi so sobbre o padrão de inicialização dos tipos primitivos no array

        // byte, short, int, long, float, double = 0
        // char = '\u0000', ''
        // String = null
    }
}
