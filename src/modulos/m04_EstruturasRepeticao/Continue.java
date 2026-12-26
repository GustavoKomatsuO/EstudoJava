package modulos.m04_EstruturasRepeticao;

public class Continue {
    public static void main(String[] args) {
        double valorTotal = 55000;
        for (int parcelaS = (int) valorTotal; parcelaS >= 1; parcelaS--) {
            double valorParcela = valorTotal / parcelaS;
            if (valorParcela < 1000) {
                continue;
            }
            System.out.println("Parcela " + parcelaS + " R$ " + valorParcela);
        }
    }
}
