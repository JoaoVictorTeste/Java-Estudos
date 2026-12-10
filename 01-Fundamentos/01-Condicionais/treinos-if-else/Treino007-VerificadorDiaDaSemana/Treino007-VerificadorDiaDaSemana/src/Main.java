import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
            7. Verificador de dia da semana
            Leia um número de 1 a 7 e exiba o nome do dia da semana correspondente
            (1 = Domingo, 2 = Segunda, ... 7 = Sábado). Se o usuário digitar um número fora desse intervalo,
            exiba "Número inválido".
       */

        Scanner input = new Scanner(System.in);

        System.out.println("Informe um numero de 1 a 7 para que exiba o nome dia da semana correspondente: ");
        int opcao = input.nextInt();

        if (opcao == 1) {
            System.out.println("Voce teclou o numero 1, então seu dia da semana é Domingo.");
        }else if (opcao == 2) {
            System.out.println("Voce teclou o numero 2, então seu dia da semana é Segunda.");
        }else if (opcao == 3) {
            System.out.println("Voce teclou o numero 3, então seu dia da semana é Terça.");
        } else if (opcao == 4) {
            System.out.println("Voce teclou o numero 4, então seu dia da semana é Quarta.");
        }else if (opcao == 5) {
            System.out.println("Voce teclou o numero 5, então seu dia da semana é Quinta.");
        }else if (opcao == 6) {
            System.out.println("Voce teclou o numero 6, então seu dia da semana é Sexta.");
        }else if (opcao == 7) {
            System.out.println("Voce teclou o numero 7, então seu dia da semana é Sabado.");
        }else{
            System.out.println("Número inválido");
        }
    }
}