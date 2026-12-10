import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        /* Nível Fácil
        2. Leia um número inteiro de 1 a 7 e use switch para exibir o dia da semana
        correspondente (1 = Domingo, 2 = Segunda...).
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Informe um numero de 1 a 7 para saber o dia da semana correspondente: ");
        int number = input.nextInt();


        switch (number) {
            case 1:
                System.out.println("1 - Domingo");
                break;
            case 2:
                System.out.println("2 - Segunda");
                break;
            case 3:
                System.out.println("3 - Terça");
                break;
            case 4:
                System.out.println("4 - Quarta");
                break;
            case 5:
                System.out.println("5 - Quinta");
                break;
            case 6:
                System.out.println("6 - Sexta");
                break;
            case 7:
                System.out.println("7 - Sabado");
                break;
            default:
        }
    }
}