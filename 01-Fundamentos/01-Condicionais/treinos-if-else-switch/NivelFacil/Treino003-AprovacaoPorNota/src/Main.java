import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        /* Nível Facil
        3. Leia a nota de um aluno (0 a 10) e exiba a situação: "Aprovado" (nota ≥ 7),
    "Recuperação" (nota entre 5 e 6.9) ou "Reprovado" (nota < 5).
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Digita a nota do aluno (0 a 10): ");
        int nota = input.nextInt();

        if (nota >= 7){
            System.out.println("Aprovado.");
        }else if(nota < 5){
            System.out.println("Reprovado!");
        }else {
            System.out.println("Recuperação.");
        }
    }
}