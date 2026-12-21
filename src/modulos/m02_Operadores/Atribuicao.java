package modulos.m02_Operadores;

public class Atribuicao {
    public static void main(String[] args) {
        // =, +=, -=, *=, /=, %=

        double bonus = 800;
        bonus += 1000;
        bonus -= 1000;

        System.out.println(bonus);

        //++, --
        int contador = 0;

        ++contador; // contador += 1
        System.out.println(contador);
        --contador;
        System.out.println(contador);
    }
}
