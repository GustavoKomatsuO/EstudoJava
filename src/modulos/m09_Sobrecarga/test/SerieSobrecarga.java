package modulos.m09_Sobrecarga.test;

import modulos.m09_Sobrecarga.model.Serie;

public class SerieSobrecarga {
    public static void main(String[] args) {
        Serie serie = new Serie();

        serie.setNome("Breaking Bad");
        serie.setGenero("Drama");
        serie.setTemporadas(5);
        serie.setEpisodios(62);
        serie.print();
        serie.init("JJk", "Drama", 3, 48);
        serie.print();
        serie.init("One Piece", "Ação", 18, 1200, 8.5);
        serie.print();
    }
}
