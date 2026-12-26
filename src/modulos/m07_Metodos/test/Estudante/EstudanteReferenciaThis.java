package modulos.m07_Metodos.test.Estudante;

import modulos.m07_Metodos.model.Estudante;

public class EstudanteReferenciaThis {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();

        estudante01.nome = "Bruto";
        estudante01.idade = 12;
        estudante01.sexo = 'M';

        estudante02.nome = "Sami";
        estudante02.idade = 17;
        estudante02.sexo = 'F';

        estudante01.print();
        estudante02.print();
    }
}
