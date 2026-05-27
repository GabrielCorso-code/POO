package classes;

import java.util.ArrayList;

public abstract class Pessoa {
    private int codigoInterno;
    private String nomeCompleto;
    private ArrayList<String> telefones = new ArrayList<>();

    public Pessoa() {}

    public Pessoa(int codigoInterno, String nomeCompleto, ArrayList<String> telefones) {
        this.codigoInterno = codigoInterno;
        this.nomeCompleto = nomeCompleto;
        this.telefones = telefones;
    }

    public int getCodigoInterno() {
        return codigoInterno;
    }

    public void setCodigoInterno(int codigoInterno) {
        this.codigoInterno = codigoInterno;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public ArrayList<String> getTelefones() {
        return telefones;
    }

    public void setTelefones(ArrayList<String> telefones) {
        this.telefones = telefones;
    }

    public String getTelefonesFormatados() {
        return String.join(", ", telefones);
    }

    @Override
    public String toString() {
        return "codigoInterno=" + codigoInterno + ", nomeCompleto=" + nomeCompleto
                + ", telefones=" + telefones;
    }
}
