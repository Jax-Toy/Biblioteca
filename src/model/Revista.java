package model;

public class Revista extends ItemBiblioteca {

    private int edicao;

    public Revista(String titulo, String autor, int edicao) {
        super(titulo, autor);
        this.edicao = edicao;
    }

    public Revista(String tituloR, int edicao) {
        super(tituloR, "Editora/Vários");
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: Revista | Título: " + getTitulo() + " | Autor: " + getAutor() + " | Edição: " + edicao);
    }
} 