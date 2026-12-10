import java.util.Scanner;

public class MiniTreino02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println(" Digite o numero " + (i + 1) + ": ");
            numeros[i] = input.nextInt();
        }

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("\n Numero " + (i + 1) + ": " + numeros[i]);
        }

        int numeroMaior = numeros[0];
        int numeroMenor = numeros[0];
        int posicaoMaior = 0;
        int posicaoMenor = 0;

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > numeroMaior) {
                numeroMaior = numeros[i];
                posicaoMaior = i;
            } else if (numeros[i] < numeroMenor) {
                numeroMenor = numeros[i];
                posicaoMenor = i;
            }
        }

        System.out.println("\nMaior: " + numeroMaior + " (posição " + (posicaoMaior + 1) + ")");
        System.out.println("Menor: " + numeroMenor + " (posição " + (posicaoMenor + 1) + ")");

        input.close();
    }
}
