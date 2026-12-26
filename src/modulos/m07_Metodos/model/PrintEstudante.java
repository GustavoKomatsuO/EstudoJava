package modulos.m07_Metodos.model;

public class PrintEstudante {

    //Agora em parametros de tipo reference, você passa a referencia do espaço em memoria do objeto,
    //logo ele não cria uma copia dos valores, e sim pega uma copia da referencia (endereço de memoria)
    //do objeto, que é onde os vaores estão alocados na memoria.
    public void print(Estudante estudante){
        System.out.println("---------------");
        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);
    }
}
