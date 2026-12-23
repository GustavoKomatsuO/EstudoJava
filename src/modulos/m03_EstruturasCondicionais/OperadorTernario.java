package modulos.m03_EstruturasCondicionais;

import java.util.Scanner;

public class OperadorTernario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double salario =scanner.nextDouble();
        String mensagemDoar = "tenho condições";
        String mensagemNaoDoar = "Não tenho condicões";

                          // associa um valor a variavel
                         // (condição) ? if true : if false
        String resultado =  (salario >= 5000) ? mensagemDoar: mensagemNaoDoar;
        System.out.println(resultado);
    }
}
