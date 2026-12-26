package modulos.m06_Classes.test;

import modulos.m06_Classes.model.Alunos;

public class AlunoTest02 {
    public static void main(String[] args) {
        Alunos aluno = new Alunos();

        //Não puxa o valor que esta no outro test
        //Porque são 2 objetos diferentes
        System.out.println(aluno.nome);
        System.out.println(aluno.idade);
        System.out.println(aluno.sexo);
    }
}
