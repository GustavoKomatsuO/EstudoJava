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
        estudante.nome = "SubstituiOriginal";
        //Quando chama novamente o metodo imprime ele ja alterou quando o metodo executou, substiuindo o valor original
        //dos objetos. Logo é uma boa pratica n alterar o valor de um objeto dentro de um metodo de parametros tipo reference
        //a menos que o objetivo do metodo seja atualizar esse objeto (como em um metodo atualizarMedia()
        //que salva a nova nota do estudante).
    }
}
