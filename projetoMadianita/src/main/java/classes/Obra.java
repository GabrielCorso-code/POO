package classes;

import java.util.ArrayList;

public class Obra {
    private String titulo;
    private String isbn;
    private int anoPublicacao;
    private String editora;
    private ArrayList<Autor> autores = new ArrayList<>();

    public Obra() {}

    public Obra(String titulo, String isbn, int anoPublicacao, String editora, ArrayList<Autor> autores) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.anoPublicacao = anoPublicacao;
        this.editora = editora;
        this.autores = autores;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public ArrayList<Autor> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<Autor> autores) {
        this.autores = autores;
    }

    public String getAutoresFormatados() {
        ArrayList<String> nomesAutores = new ArrayList<>();
        for (Autor autor : autores) {
            nomesAutores.add(autor.toString());
        }
        return String.join(", ", nomesAutores);
    }

    @Override
    public String toString() {
        return "Obra: titulo=" + titulo + ", isbn=" + isbn + ", anoPublicacao="
                + anoPublicacao + ", editora=" + editora + ", autores=" + autores;
    }
}
