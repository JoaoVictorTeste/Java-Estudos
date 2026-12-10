import java.util.Scanner;

public class MiniTreino04 {
    public static void main(String[] args) {
        /*
        🏋️ Atividade 4: Soma e média

        Crie um array int[] com 5 números digitados pelo usuário.
        Calcule e mostre:

        A soma de todos os números
        A média (com casas decimais)

        Exemplo de saída, digitando 10, 7, 8, 5, 9:
        */

        Scanner input = new Scanner(System.in);

        int[] numeros = new int[5];

        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o " + (i + 1) + " numero: ");
            numeros[i] = input.nextInt();
            soma += numeros[i];
        }
        System.out.println("Soma: " + soma);

        double media = (double) soma / numeros.length;

        System.out.println("Media: " + media);

        int numerosAcimaDaMedia = 0;
        for (int i = 0; i < numeros.length - 1; i++) {
            if (numeros[i] > media) {
                numerosAcimaDaMedia++;
            }
        }

        System.out.println("Acima da media: " + numerosAcimaDaMedia);
    }
}
