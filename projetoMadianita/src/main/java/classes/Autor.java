package classes;

public class Autor {
    private String nome;
    private String nacionalidade;

    public Autor() {}

    public Autor(String nome, String nacionalidade) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public boolean possuiMesmosDados(String nome, String nacionalidade) {
        return this.nome.equalsIgnoreCase(nome)
                && this.nacionalidade.equalsIgnoreCase(nacionalidade);
    }

    @Override
    public String toString() {
        return "Autor: nome=" + nome + ", nacionalidade=" + nacionalidade;
    }
}
