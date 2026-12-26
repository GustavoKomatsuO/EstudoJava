package modulos.m06_Classes.test;

import modulos.m06_Classes.model.Alunos;
import modulos.m06_Classes.model.Professor;

public class AlunoEProfessorTest {
    public static void main(String[] args) {
       Alunos alunos = new Alunos();
       Professor prof = new Professor();

       prof.nome = "Professor Matematica";
       prof.idade = 25;
       prof.sexo = 'M';

        System.out.printf("%s - %d - %s",prof.nome,prof.idade, prof.sexo);
    }
}
