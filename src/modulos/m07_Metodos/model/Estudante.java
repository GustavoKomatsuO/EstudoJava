package modulos.m07_Metodos.model;

public class Estudante {
    public String nome;
    public int idade;
    public char sexo;

    //Aqui o print ja tem acesso as informações do objeto porque ele ja esta la dentro dele
    //Logo o this é a referencia que aponta o valor das variaveis que estão aqui no objeto,
    //assim não precisando de uma copia da referencia em memoria deles.
    public void print(){
        System.out.println("--------------");
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.sexo);
    }
}
