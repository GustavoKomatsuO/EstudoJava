package modulos.m07_Metodos.test.Calculadora;

import modulos.m07_Metodos.model.Calculadora;

public class CalculadoraAlteraNumeros {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        int num1 = 1;
        int num2 = 2;
        calculadora.alteraNumeros(num1,num2);
        System.out.println("No test: ");
        System.out.println(num1);
        System.out.println(num2);
    }
}
