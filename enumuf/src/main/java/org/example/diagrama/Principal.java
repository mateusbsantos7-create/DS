package org.example.diagrama;

public class Principal {

    static void main() {

        Pessoa p1 = new Pessoa("Son Goku",34, Sexo.MASCULINO,
                new Endereco("Alameda 2","12","Salvador",Unidade.BAHIA));

        System.out.println(p1.toString());

    }
}
