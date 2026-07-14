package model;

public class Livro extends ItemBiblioteca implements Emprestavel {
    private boolean emprestado;

    public Livro(String titulo, String autor) {
        super(titulo, autor);
        this.emprestado = false;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: " + getTipo() + " | Título: " + getTitulo() + " | Autor: " + getAutor() + " | Emprestado: " + (emprestado ? "Sim" : "Não"));
    }

    @Override
    public void emprestar() {
        this.emprestado = true;
    }

    @Override
    public void devolver() {
        this.emprestado = false;
    }

    @Override
    public boolean isEmprestado() {
        return emprestado;
    }

    public String getTipo() {
        return "Livro";
    }
}