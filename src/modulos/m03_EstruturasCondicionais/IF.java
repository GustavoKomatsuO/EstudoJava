package modulos.m03_EstruturasCondicionais;

public class IF {
    public static void main(String[] args) {
        int idade = 17;
        boolean isAutorizadoBeber = idade>=18;

        if (isAutorizadoBeber){
            System.out.println("Pode");
        }
        if (!isAutorizadoBeber){ //é igual a isAutoizadoBeber == false
            System.out.println("Pode n bro");
        }


    }
}
