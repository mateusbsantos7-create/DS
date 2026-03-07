package org.example.relacaodeclasse;

public class Endereco {
    private String longadouro;
    private String numero;
    private String cidade;

    public Endereco(String longadouro, String numero, String cidade) {
        this.longadouro = longadouro;
        this.numero = numero;
        this.cidade = cidade;
    }

    public String getLongadouro() {
        return longadouro;
    }

    public void setLongadouro(String longadouro) {
        this.longadouro = longadouro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}
