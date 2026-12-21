package modulos.m01_TiposPrimitivos;

public class UsandoStrings {
    public static void main(String[] args) {
        //Strings não são tipos primitivos, e sim um tipo de referencia/uma classe
        String nome = "Nome doido";

        var nomeDnv = "Olha ele denovo"; // var aceita os tipos primitivos e String
        System.out.println(nome+" "+nomeDnv);
    }
}
