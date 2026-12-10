import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*   10. Aprovação de cartão de crédito
        Leia a renda mensal e a pontuação de crédito (score, de 0 a 1000) de uma pessoa. Regras:

        Se a renda for menor que R$ 1.500, negar direto ("Renda insuficiente")
        Se a renda for maior ou igual a R$ 1.500, exigir que o score seja pelo menos 600
        Caso contrário, negar por "Score insuficiente"

         */
        Scanner input = new Scanner(System.in);

        System.out.println("Qual sua renda mensal? ");
        double renda = input.nextDouble();

        System.out.println("Qual seu score ? (0 a 1000): ");
        int score = input.nextInt();

        if (renda < 1500) {
            System.out.println("Renda insuficiente!");
        }else if (renda >= 1500 && score >= 600) {
            System.out.println("Renda aprovada e score!!");
        }else {
            System.out.println("Score insuficiente!");
        }
    }
}