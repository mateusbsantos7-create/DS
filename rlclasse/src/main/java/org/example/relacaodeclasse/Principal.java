package org.example.relacaodeclasse;

public class Principal {
    static void main() {

        Cliente cl1 = new Cliente("Gohan",23,
                new Endereco("23A","23","Salvador"));

        System.out.println("Cliente: " + cl1.getNome());

    }
}
