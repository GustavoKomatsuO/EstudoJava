package modulos.m04_EstruturasRepeticao.exercicios;

public class BreakParcelasCarro {
    public static void main(String[] args) {
        double valor = 55300;
        double parcela = 0;
        int cont = 0;
        while(parcela <= valor){
            parcela += 1000;
            ++cont;
        }
        System.out.println(cont);


        double valorTotal = 55300;
        for (int parcelaS = 1; parcelaS <= valorTotal; parcelaS++) {
            double valorParcela = valorTotal / parcelaS;
            if (valorParcela < 1000) {
                break;
            }
            System.out.println("Parcela " + parcelaS + " R$ " + valorParcela);
        }

    }
}
