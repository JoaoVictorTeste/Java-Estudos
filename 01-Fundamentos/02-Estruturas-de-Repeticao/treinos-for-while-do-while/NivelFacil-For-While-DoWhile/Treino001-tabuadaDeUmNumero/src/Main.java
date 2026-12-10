import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        1. (for) Exiba a tabuada de um número lido pelo usuário, de 1 a 10
        */
        Scanner input = new Scanner(System.in);

        System.out.println("Informe um numero para saber a tabuada: ");
        int tabuada = input.nextInt();

        for (int i = 1; i <= 10 ; i++) {
            System.out.println(tabuada + " x " + i + " = " + tabuada*i );
        }
    }
}