import java.util.Scanner;

public class TestandoOArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] temp = new int[6];

        for (int i = 0; i < temp.length; i++) {
            System.out.print("Digite a temperatura " + (i + 1) + ": ");
            temp[i] = sc.nextInt();
        }

        for (int i = 0; i < temp.length; i++) {
            System.out.println("Temperatura " + (i + 1) + ": " + temp[i]);
        }

        /*
        O (i + 1) serve só para mostrar “1, 2, 3...” para o usuário, enquanto o índice real começa em 0.

        Quando usar cada forma?
        { ... }: quando você já sabe os valores na hora de escrever o código.
        new tipo[tamanho]: quando você sabe quantas posições precisa, mas os valores vêm depois (digitados, calculados, etc.).
         */
    }
}