package modulos.m03_EstruturasCondicionais.exercicios;

import java.util.Scanner;

public class SwitchExercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o dia : ");
        byte dia = scanner.nextByte();
        //acabei fazendo sem querer na aula 25KKKKK

        switch (dia){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.print("Dia util");
                break;
            case 6:
            case 7:
                System.out.print("Fim de semana");
                break;
            default:
                System.out.print("Digite dia valido");
                break;
        }
    }
}
