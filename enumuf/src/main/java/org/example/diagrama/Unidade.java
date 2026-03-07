package org.example.diagrama;

public enum Unidade {
    BAHIA ("Bahia", "BA"),
    SERJIPE ("Serjipe", "SE"),
    PARANA ("Paraná", "PR");

    private String estado;
    private String sigla;

    public String getEstado() {
        return estado;
    }

    public String getSigla() {
        return sigla;
    }

    Unidade(String estado, String sigla) {
        this.estado = estado;
        this.sigla = sigla;


    }
}
