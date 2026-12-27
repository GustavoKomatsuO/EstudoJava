package modulos.m09_Sobrecarga.model;

public class Serie {
    private String nome;
    private String genero;
    private int temporadas;
    private int episodios;
    private double notaIMDB;

    public void init(String nome, String genero, int temporadas, int episodios){
        this.nome = nome;
        this.temporadas = temporadas;
        this.genero = genero;
        this.episodios = episodios;
    }

    public void init(String nome, String genero, int temporadas, int episodios, double notaIMDB){
        init(nome, genero, temporadas, episodios);
        this.notaIMDB = notaIMDB;
    }
    public void print(){
        System.out.println("--------------------");
        System.out.println(this.nome);
        System.out.println(this.genero);
        System.out.println(this.temporadas);
        System.out.println(this.episodios);
        System.out.println(this.notaIMDB);
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return nome;
    }

    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    public double getNotaIMDB() {
        return notaIMDB;
    }

    public void setNotaIMDB(double notaIMDB) {
        this.notaIMDB = notaIMDB;
    }

}
