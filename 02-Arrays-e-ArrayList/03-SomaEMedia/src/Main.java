import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* 🟢 Exercício 3 — Soma e média dos números
            Objetivo: praticar array, soma e média.
            Crie um programa que leia 6 números inteiros e armazene-os em um array.
            Depois, o programa deve:
            1. Mostrar todos os números digitados.
            2. Calcular e mostrar a soma de todos os números.
            3. Calcular e mostrar a média dos números.
            4. Mostrar quantos números são maiores que a média.
         */

        Scanner input = new Scanner(System.in);

        int[] numeros = new int[6];

        //digitar 6 numeros:
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite um numero 6 vez: ");
            numeros[i] = input.nextInt();
        }

        //Mostrar todos os numeros digitados
        System.out.println("Numeros digitados: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " " + "\n");
        }

        //Calcular e mostrar a soma de todos os números.
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }
        System.out.println("Soma dos digitados: " + soma);

        // Calcular e mostrar a média dos números.
        double media = (double) soma / numeros.length;
        System.out.println("A média: " + media);


        //Mostrar quantos números são maiores que a média.
        int quantidadeMaiores = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > media) {
                quantidadeMaiores++;
            }
        }
        System.out.println("Os numeros maiores que a média: " + quantidadeMaiores);

    }
}