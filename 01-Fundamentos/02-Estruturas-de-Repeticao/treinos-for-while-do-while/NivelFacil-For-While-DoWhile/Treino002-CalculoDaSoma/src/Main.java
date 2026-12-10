import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        2. (for) Leia 10 números e calcule a soma de todos eles (você já sabe a quantidade: 10.)
        */
        Scanner input = new Scanner(System.in);

        int soma = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Digite o numero " + i + ": ");
            int numero = input.nextInt();
            soma += numero;
        }

        System.out.println("A soma dos 10 numeros é " + soma);
    }
}