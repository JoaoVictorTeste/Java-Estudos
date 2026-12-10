import java.util.Scanner;

public class MiniTreino01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o numero " + (i + 1) + " :");
            numeros[i] = input.nextInt();
        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("O numero " + (i + 1) + " : " + numeros[i]);
        }

        int numeroMaior = numeros[0];
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > numeroMaior) {
                numeroMaior = numeros[i];
            }
        }
        System.out.println("O numero maior foi: " + numeroMaior);

        /*
        Lição para guardar:
        Quando você procura o maior (ou o menor) valor, nunca comece com um número inventado (0, 1, 1000...).
        Comece sempre com um valor do próprio array. Esse erro aparece muito em entrevistas e provas.
        */


    }
}
