import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         /*4. (do-while) Peça ao usuário para digitar um número entre 1 e 10. Se ele digitar
             fora desse intervalo, peça novamente, repetindo até ele digitar um valor válido
             (pense: por que aqui você precisa ler pelo menos uma vez antes de checar se é
             válido?).
         */
        Scanner input = new Scanner(System.in);
        int num;

        do {
            System.out.println("Digita um numero entre 1 e 10: ");
            num = input.nextInt();
        } while (num < 1 || num > 10);

        System.out.println("Você digitou: " + num);
    }
}