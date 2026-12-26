package modulos.m06_Classes.test;

import modulos.m06_Classes.model.Alunos;

public class AlunoTest {
    public static void main(String[] args) {
        Alunos aluno = new Alunos();

        aluno.nome = "Estudante";
        aluno.idade = 18;
        aluno.sexo = 'M';
        System.out.println(aluno.nome);
        System.out.println(aluno.idade);
        System.out.println(aluno.sexo);
    }
}
