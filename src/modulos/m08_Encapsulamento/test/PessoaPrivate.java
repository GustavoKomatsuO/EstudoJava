package modulos.m08_Encapsulamento.test;

import modulos.m08_Encapsulamento.model.Pessoa;

public class PessoaPrivate {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();

        pessoa.setNome("Pessoa");
        pessoa.setIdade(-2);
        pessoa.setSexo('M');

        pessoa.print();

        System.out.println("-------------");
        System.out.printf("getNome: %s\n",pessoa.getNome());
        System.out.printf("getIdade: %d\n",pessoa.getIdade());
        System.out.printf("getNome: %s",pessoa.getSexo());
    }
}
