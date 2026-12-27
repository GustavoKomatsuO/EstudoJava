package modulos.m08_Encapsulamento.test;

import modulos.m08_Encapsulamento.model.Funcionario;

public class FuncionarioMedia {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Jorge");
        funcionario.setIdade(24);
        funcionario.setSalario(new double[]{900, 1200, 2000});

        funcionario.print();
        funcionario.mediaSalarios();
        System.out.println("\n"+funcionario.getMedia());

    }
}
