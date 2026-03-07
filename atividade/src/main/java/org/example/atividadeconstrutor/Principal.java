package org.example.atividadeconstrutor;

public class Principal {
    static void main() {

        Livro l1 = new Livro("Cartas de um diabo para seu aprendiz","C.S Lewis","340",60);

        System.out.println("Livro: " + l1.getLivro());
    }
}
