package modulos.m04_EstruturasRepeticao.exercicios;

public class ParesImpares_UmAteCem {
    public static void main(String[] args) {
        int cem = 100;
        for (int i = 1; i <= cem; i++) {
            String par;
            System.out.println(par = (i%2 == 0) ? ("Par = "+i) : ("Impar = "+i));
        }
    }
}
