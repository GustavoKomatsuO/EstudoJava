package modulos.m05_Arrays;

public class IterarArrays {
    public static void main(String[] args) {
        String[] nomes = new String[3];
        
        nomes[0] = "Oi";
        nomes[1] = "Ola";
        nomes[2] = "Fi";

        for (int i = 0; i < nomes.length; i++) {
            System.out.print(nomes[i]+"\n");
        }
    }
}
