import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* 3. (while) Leia números até que o usuário digite 0, e conte quantos números
        positivos e quantos negativos foram digitados (pense: você não sabe quantos
        números serão digitados até acontecer o 0).
        */

        Scanner input = new Scanner(System.in);
        int num = 0;
        do {
            System.out.println("Informe um numero: ");
            num = input.nextInt();

        }
        while (num != 0);

    }
}