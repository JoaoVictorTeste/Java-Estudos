import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        /* Exercício 2 — Classificação por idade
        Crie um programa que peça:
        Nome da pessoa
        Idade

        Depois classifique a pessoa:
        Menor que 12 anos → CRIANÇA
        De 12 até 17 anos → ADOLESCENTE
        De 18 até 59 anos → ADULTO
       60 anos ou mais → IDOSO
       Mostre o nome e a classificação. */

        Scanner input = new Scanner(System.in);

        String nome;
        int idade;

        System.out.println("Digita seu nome: ");
        nome = input.nextLine();

        System.out.println("Qual sua idade? ");
        idade = input.nextInt();


        System.out.println("Seu nome é " + nome);
        System.out.println("Sua idade é "+ idade);


        if(idade >= 18){
            System.out.println("Voce é adulto.");
        } else if (idade >= 12) {
            System.out.println("Voce é adolecesnte.");
        } else if (idade < 12) {
            System.out.println("Voce é criança.");
        }else{
            System.out.println("Voce é idoso.");
        }


    }
}