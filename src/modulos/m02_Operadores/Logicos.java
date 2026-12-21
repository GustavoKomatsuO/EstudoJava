package modulos.m02_Operadores;

public class Logicos {
    public static void main(String[] args) {
        // && (and), || (or) (Sempre retorna booleano)

        int idade = 35;
        double salario = 3500;

        boolean isDentroDaLeiAND = idade > 30 &&  salario >= 4612; //ambas as condições precisam ser verdadeiras
        boolean isDentroDaLeiOR = idade > 30 || salario >= 4612; //Apenas uma das condições precisa ser verdadeira

        System.out.println(isDentroDaLeiAND);
        System.out.println(isDentroDaLeiOR);
    }
}
