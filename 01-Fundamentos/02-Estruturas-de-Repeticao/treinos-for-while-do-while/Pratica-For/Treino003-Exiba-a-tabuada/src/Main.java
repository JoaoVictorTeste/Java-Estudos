import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 3 - (for) Exiba a tabuada do 7 (de 1 a 10).

        Scanner input = new Scanner(System.in);

        int numero = 7;
        for (int i = 1; i <= 10; i++ ) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
    }
}