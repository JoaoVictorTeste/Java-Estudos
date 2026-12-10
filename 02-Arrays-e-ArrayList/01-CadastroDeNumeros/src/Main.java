import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* 🟢 Exercício 1 — Cadastro de números
              Objetivo: praticar array e repetição.
              Crie um programa em Java que leia 6 números inteiros e armazene todos em um array.
              Depois, o programa deve:
                1. Mostrar todos os números digitados.
                2. Mostrar apenas os números pares.
                3. Contar e exibir quantos números pares foram digitados.
        */

        Scanner input = new Scanner(System.in);

        int[] numeros = new int[6];

        // digitar os numeros:
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite um numero: ");
            numeros[i] = input.nextInt();
        }

        //quantos numeros digitados em ordem:
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        System.out.println("Números pares:");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();

        //qtds numeros pares:
        int quantidadePares = 0;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                quantidadePares++;
            }
        }
        System.out.print("Quantidade de pares: " + quantidadePares);
    }
}