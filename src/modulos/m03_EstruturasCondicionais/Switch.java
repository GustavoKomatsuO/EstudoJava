package modulos.m03_EstruturasCondicionais;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o dia : ");
        byte dia = scanner.nextByte();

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

        System.out.print("\nDigite qual é seu genero : ");
        char sexo =  scanner.next().charAt(0);

        switch (sexo){
            case 'M':
                System.out.print("Homi");
                break;
            case 'F':
                System.out.print("Muie");
                break;
            default:
                System.out.printf("M ou F");
                break;
        }
    }
}
