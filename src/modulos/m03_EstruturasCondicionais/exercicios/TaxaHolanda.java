package modulos.m03_EstruturasCondicionais.exercicios;

import java.util.Scanner;

public class TaxaHolanda {
    public static void main(String[] args) {
        //Aula 24 foi apenas resolução desse exercicio (o meu esta correto)
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o seu salario : ");
        double salario = scanner.nextDouble();
        double salarioLiquido;

        if (salario < 34713){
            salarioLiquido = salario - salario * 0.0970;
        }
        else if (salario >= 34713 && salario < 68507) {
            salarioLiquido = salario - salario * 0.3735;
        }
        else{
            salarioLiquido = salario - salario * 0.4950;
        }

        System.out.printf("Seu salario é %.2f", salarioLiquido);
    }
}
