import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /*🟢 Exercício 2 — Pesquisa de números
            Objetivo: praticar array, comparação e contagem.
            Crie um programa em Java que leia 8 números inteiros e armazene-os em um array.
            Depois, o programa deve:
            1. Mostrar todos os números digitados.
            2. Pedir ao usuário um número para pesquisar.
            3. Informar quantas vezes esse número aparece no array.
            4. Se não aparecer nenhuma vez, exibir Valor não localizado na amostragem.
         */

        Scanner input = new Scanner(System.in);

        int[] numeros = new int[8];

        // Numeros para digitar:
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite um numero: " );
            numeros[i] = input.nextInt();
        }

        //Mostrar numeros digitados:
        System.out.println("Numeros digitados: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }

        //Pedir ao usuário um número para pesquisar
        System.out.println("Digite um número para pesquisar: ");
        int pesquisa = input.nextInt();

        System.out.println(pesquisa);

        // qtd de numero
        int quantidade = 0;

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] == pesquisa) {
                quantidade++;
            }
        }

        // Verifique se encontrou algum número
        if (quantidade == 0) {
            System.out.println("Valor não localizado na amostragem");
        } else {
            System.out.println("O número apareceu " + quantidade + " vezes.");
        }
    }
}