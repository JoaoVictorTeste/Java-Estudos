import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        /* Nível Facil
         4. Leia um número e use switch para dizer se ele é par ou ímpar (dica: pense no
        resto da divisão por 2 como o valor do switch).
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um numero para saber se é impar ou par: ");
        int numb = input.nextInt();

        switch (numb % 2) {
            case 0:
                System.out.println("O numero informado foi " + numb + ". Então ele é par.");
                break;
            case 1:
                System.out.println("O numero informado foi " + numb + ". Então ele é impar.");
                break;
        default:
        }
    }
}