package modulos.m01_TiposPrimitivos.exercicios;

public class Casting {
    public static void main(String[] args) {
        int idadeInt = 1000;
        byte idadeByte = (byte)1000; //usei o casting para forçar a entrada de um tipo/ corta alguns bits
        double salarioDouble = 1000.0; //O padrão é double
        double salarioDouble2 = 1000.0D;
        float salarioFloa = 1000.0F;
        long numeroGrande = 100000L;

        System.out.println(idadeByte);
    }
}
