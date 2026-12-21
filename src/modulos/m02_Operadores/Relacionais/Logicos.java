package modulos.m02_Operadores.Relacionais;

public class Logicos {
    public static void main(String[] args) {
        // < > <= >= == != (Sempre retorna booleano)

        boolean isCincoMaiorQueDez = 5 >10;
        boolean isCincoMenorQueDez = 5 <10;
        boolean isCincoIgualQueDez = 5==10;
        boolean isCincoDiferenteQueDez = 5!=10;

        System.out.println(isCincoMaiorQueDez);
        System.out.println(isCincoMenorQueDez);
        System.out.println(isCincoIgualQueDez);
        System.out.println(isCincoDiferenteQueDez);
    }

}
