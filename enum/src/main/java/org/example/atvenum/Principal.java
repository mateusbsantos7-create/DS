package org.example.atvenum;

public class Principal {
    static void main() {
        Pessoa p1 = new Pessoa("Goku",Status.ABERTO);

        System.out.println("Cliente: " + p1.getNome() + " Status: " + Status.ABERTO);
    }
}
