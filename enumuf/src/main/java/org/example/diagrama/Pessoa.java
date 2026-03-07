package org.example.diagrama;

public class Pessoa {

    private String nome;
    private int idade;
    private Sexo genero;
    private Endereco localidade;

    public Pessoa(String nome, int idade, Sexo genero, Endereco localidade) {
        this.nome = nome;
        this.idade = idade;
        this.genero = genero;
        this.localidade = localidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Sexo getGenero() {
        return genero;
    }

    public void setGenero(Sexo genero) {
        this.genero = genero;
    }

    public Endereco getLocalidade() {
        return localidade;
    }

    public void setLocalidade(Endereco localidade) {
        this.localidade = localidade;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", genero=" + genero +
                ", localidade=" + localidade +
                '}';
    }
}
