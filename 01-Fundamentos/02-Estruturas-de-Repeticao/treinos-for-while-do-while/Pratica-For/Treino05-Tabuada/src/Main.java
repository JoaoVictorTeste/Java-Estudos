import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        /*  Faça um programa que use for para mostrar a tabuada do 7, de 1 até 10.
         */

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um numero para saber sua tabuada: ");
        int numero = input.nextInt();

        for (int i = 0; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + numero * i);
        }
    }
}