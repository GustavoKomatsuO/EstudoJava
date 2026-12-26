package modulos.m07_Metodos.exercicios.test;

import modulos.m07_Metodos.exercicios.model.Funcionario;

public class FuncionarioMedia {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        funcionario.nome = "Jorge";
        funcionario.idade = 24;
        funcionario.salario = new double[]{900, 1200, 2000};

        funcionario.print();
        funcionario.mediaSalarios();
    }
}
