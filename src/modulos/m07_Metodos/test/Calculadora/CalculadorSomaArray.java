package modulos.m07_Metodos.test.Calculadora;

import modulos.m07_Metodos.model.Calculadora;

public class CalculadorSomaArray {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        int[] numeros = { 100, 200, 300};

        calculadora.somaArray(numeros);
        System.out.println("\n--------------");
        calculadora.somaVarArgs(200,200,200);

    }
}
