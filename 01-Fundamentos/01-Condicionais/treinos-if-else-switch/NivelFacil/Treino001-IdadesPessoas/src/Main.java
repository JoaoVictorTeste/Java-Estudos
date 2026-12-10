import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        /*  Nível Fácil:
        01 - Leia a idade de uma pessoa e diga se ela é "Criança" (até 12), "Adolescente" (13
         a 17) ou "Adulto" (18+).
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Qual sua idade: ");
        int idade = input.nextInt();

        if (idade >= 18){
            System.out.println("Voce é adulto!");
        } else if (idade <= 12 ) {
            System.out.println("Voce é criança!");
        }else {
            System.out.println("Voce é adolescente!");
        }
    }
}