import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        // EX01 Crie um programa que peça ao usuario:
        // Calcule a média das tres notas. Informe aprovado etc...

        Scanner input = new Scanner(System.in);

        String nome;
        double nota01;
        double nota02;
        double nota03;

        System.out.println("Qual nome do aluno? ");
        nome = input.nextLine();

        System.out.println("Informe a primeira nota: ");
        nota01 = input.nextDouble();

        System.out.println("Informe a segunda nota: ");
        nota02 = input.nextDouble();

        System.out.println("Informe a terceira nota: ");
        nota03 = input.nextDouble();

        double media = (nota01 + nota02 + nota03) / 3;

        System.out.println("Nome do aluno: " + nome);

        if (media >= 7){
            System.out.println("Aluno " + nome + " foi aprovado!");
        }else if(media >= 5 ){
            System.out.println("Aluno " + nome + " " + "Ficou de recuperação!");
        }else{
            System.out.println("Aluno " + nome + "Reprovado!");
        }

        System.out.println("Sua média foi "+ media);
    }
}