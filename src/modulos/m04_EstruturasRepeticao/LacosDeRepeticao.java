package modulos.m04_EstruturasRepeticao;

public class LacosDeRepeticao {
    public static void main(String[] args) {
        // while, do while, for


        //while
        int contador = 0;
        int ultimoNum = 6;
        int total = 0;
        System.out.println("While:");
        while(contador < ultimoNum){
            ++contador;
            total = total + contador;
            System.out.print(contador);
            if (contador != ultimoNum) {
                System.out.print(" + ");
            }else{
                System.out.print(" = "+ total);
            }
        }

        //do while
        do {
            System.out.println("\n\nSo mostrando do while");
        }while (contador > 10);


        //for
        int totalFor = 0;
        int ultimoNumFor = 5;
        System.out.println("\nFor:");
        for (int i = 1; i <= ultimoNumFor; i++) {
            totalFor = totalFor + i;
            System.out.print(i);
            if (i != ultimoNumFor) {
                System.out.print(" + ");
            }else{
                System.out.print(" = "+ totalFor);
            }
        }
    }
}
