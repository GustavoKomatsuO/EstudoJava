package modulos.m04_EstruturasRepeticao;

public class Break {
    public static void main(String[] args) {

        int num = 75;
        int cont = 0;
        while (true){
            ++cont;
            System.out.println(++num );
            if (cont == 25){
                break;
            }
        }
    }
}
