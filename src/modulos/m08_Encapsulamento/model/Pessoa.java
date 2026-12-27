package modulos.m08_Encapsulamento.model;

public class Pessoa {
    private String nome;
    private int idade;
    private char sexo;

    //Na aula 55 ele apenas disse que não é bom usa o get ao ives de this, porque o this ele ja pega o
    //valor que esta guardado no espaço em memoria.
    public void print(){
        System.out.println("-------------");
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.sexo);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade){
        if (idade < 0){
            System.out.println("Invalido");
        }
        else{
            this.idade = idade;
        }
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public char getSexo() {
        return sexo;
    }
}
