package modulos.m07_Metodos.test.Estudante;

import modulos.m07_Metodos.model.Estudante;
import modulos.m07_Metodos.model.PrintEstudante;

public class EstudanteParametrosReference {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        PrintEstudante printEstudante = new PrintEstudante();

        estudante01.nome = "Bruto";
        estudante01.idade = 12;
        estudante01.sexo = 'M';

        estudante02.nome = "Sami";
        estudante02.idade = 17;
        estudante02.sexo = 'F';

        printEstudante.print(estudante01);
        printEstudante.print(estudante02);
        System.out.println("\n======================\n");
        printEstudante.print(estudante01);
        printEstudante.print(estudante02);
    }
}
