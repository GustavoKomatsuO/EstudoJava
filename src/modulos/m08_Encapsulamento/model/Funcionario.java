package modulos.m08_Encapsulamento.model;

public class Funcionario {
    private String nome;
    private int idade;
    private double[] salario;
    private double media = 0;

    public void print(){
        System.out.println("-----------");
        System.out.printf("Nome: %s\n",this.nome);
        System.out.printf("Idade: %d\n",this.idade);
        for (int i = 0; i < salario.length; i++) {
            System.out.printf("Salario[%d] = %.2f\n",i,this.salario[i]);
        }
    }

    public void mediaSalarios(){
        if (salario == null || salario.length == 0) {
            return;
        }
        double soma = 0;
        for (int i = 0; i < this.salario.length; i++) {
            soma += this.salario[i];
        }
        media = soma / this.salario.length;
        System.out.printf("\nMedia = %.2f",media);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double[] getSalario() {
        return salario;
    }

    public void setSalario(double[] salario) {
        this.salario = salario;
    }

    public double getMedia() {
        return media;
    }
}
