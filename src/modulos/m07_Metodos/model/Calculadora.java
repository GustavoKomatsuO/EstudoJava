package modulos.m07_Metodos.model;

import java.util.Scanner;

public class Calculadora {

    public void somar(){
        Scanner scanner = new Scanner(System.in);

        int num = 0;
        int somar = 0;
        while (true){
            System.out.print("Digite o num: ");
            num = scanner.nextInt();
            somar = somar + num;
            if (num == 0){
                break;
            }
        }
        System.out.printf("Soma deu igual a: %d\n",somar);
    }

    public void subtrair(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o num: ");
        int subtrair = scanner.nextInt(); // O 1º número define o valor inicial

        while (subtrair != 0) {
            System.out.print("Digite o num: ");
            int num = scanner.nextInt();
            if (num == 0) {
                break;
            }
            subtrair = subtrair - num;
        }
        System.out.printf("subtração deu igual a: %d", subtrair);
    }

    public void multiplica(int num01){
        Scanner scanner = new Scanner(System.in);
        int multiplica = num01;

        while ( num01 != 0){
            System.out.print("Digite o num: ");
            num01 = scanner.nextInt();

            if (num01 == 0){
                break;
            }

            multiplica = multiplica * num01;
        }
        System.out.printf("Multiplicação deu igual a: %d\n",multiplica);
    }

    public double dividir(double num01){
        Scanner scanner = new Scanner(System.in);
        double divisao = num01;

        while (num01 != 0){
            System.out.print("Digite o num: ");
            num01 = scanner.nextDouble();

            if (num01 == 0){
                break;
            }
            divisao = divisao / num01;
        }
        return divisao;
    }

    //Aula 47 é apenas ele explicando que da para usar o return em metodos void, usar o return como um break.
}
