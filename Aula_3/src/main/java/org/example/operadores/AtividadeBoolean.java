package org.example.operadores;

import java.util.Scanner;

public class AtividadeBoolean {
    public static void main(String[] args) {

        Scanner su = new Scanner(System.in);

        String u1 = "Goku";
        int s1 = 1234;

        System.out.println("Usuário: ");
        String nome = su.nextLine();
        System.out.println("Senha: ");
        int senha = su.nextInt();



if (nome.equals("Goku") && senha == 1234) {
    System.out.println("Seja Bem-Vindo " + nome);
}
else {
        System.out.println("Usuário ou senha incorretos");
        }
    }




}
