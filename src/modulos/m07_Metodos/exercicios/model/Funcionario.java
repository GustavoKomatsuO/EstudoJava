package modulos.m07_Metodos.exercicios.model;

public class Funcionario {
    public String nome;
    public int idade;
    public double[] salario;

    public void print(){
        System.out.println("-----------");
        System.out.printf("Nome: %s\n",this.nome);
        System.out.printf("Idade: %d\n",this.idade);
        for (int i = 0; i < salario.length; i++) {
            System.out.printf("Salario[%d] = %.2f\n",i,this.salario[i]);
        }

    }

    public void mediaSalarios(){
        double soma = 0;
        double media = 0;
        for (int i = 0; i < this.salario.length; i++) {
            soma += this.salario[i];
        }
        media = soma / this.salario.length;
        System.out.printf("\nMedia = %.2f",media);
    }
}
