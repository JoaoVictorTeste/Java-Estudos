import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero = 0;

        System.out.println("Digite um numero: ");
        numero = input.nextInt();
        if (numero % 2 == 0){
        System.out.println("Numero digitado foi " + numero + ".Então ele é par");
        }else {
            System.out.println("Numero digitado foi " + numero + ". Então é impar.");
        }
    }
}