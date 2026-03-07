package org.example.atvenum;

public class Pessoa {

    private String nome;


    public Pessoa(String nome, Status aberto) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
