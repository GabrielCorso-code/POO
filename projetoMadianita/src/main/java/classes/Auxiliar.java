package classes;

import java.util.ArrayList;

public class Auxiliar extends Pessoa {
    private String turnoTrabalho;

    public Auxiliar() {}

    public Auxiliar(int codigoInterno, String nomeCompleto, ArrayList<String> telefones, String turnoTrabalho) {
        super(codigoInterno, nomeCompleto, telefones);
        this.turnoTrabalho = turnoTrabalho;
    }

    public String getTurnoTrabalho() {
        return turnoTrabalho;
    }

    public void setTurnoTrabalho(String turnoTrabalho) {
        this.turnoTrabalho = turnoTrabalho;
    }

    @Override
    public String toString() {
        return "Auxiliar: " + super.toString() + ", turnoTrabalho=" + turnoTrabalho;
    }
}
