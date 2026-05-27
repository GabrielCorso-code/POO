package classes;

import java.util.ArrayList;

public class Bibliotecario extends Pessoa {
    private String crb;
    private String areaAtuacao;

    public Bibliotecario() {}

    public Bibliotecario(int codigoInterno, String nomeCompleto, ArrayList<String> telefones, String crb, String areaAtuacao) {
        super(codigoInterno, nomeCompleto, telefones);
        this.crb = crb;
        this.areaAtuacao = areaAtuacao;
    }

    public String getCrb() {
        return crb;
    }

    public void setCrb(String crb) {
        this.crb = crb;
    }

    public String getAreaAtuacao() {
        return areaAtuacao;
    }

    public void setAreaAtuacao(String areaAtuacao) {
        this.areaAtuacao = areaAtuacao;
    }

    @Override
    public String toString() {
        return "Bibliotecario: " + super.toString() + ", crb=" + crb
                + ", areaAtuacao=" + areaAtuacao;
    }
}
