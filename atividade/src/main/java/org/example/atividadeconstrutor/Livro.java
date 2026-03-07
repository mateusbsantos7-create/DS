package org.example.atividadeconstrutor;

public class Livro {
    private String livro;
    private String autor;
    private String num_paginas;
    private int preco;

    public Livro(String livro, String autor, String num_paginas, int preco) {
        this.livro = livro;
        this.autor = autor;
        this.num_paginas = num_paginas;
        this.preco = preco;
    }

    public String getLivro() {
        return livro;
    }

    public void setLivro(String livro) {
        this.livro = livro;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getNum_paginas() {
        return num_paginas;
    }

    public void setNum_paginas(String num_paginas) {
        this.num_paginas = num_paginas;
    }

    public int getPreco() {
        return preco;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }
}
