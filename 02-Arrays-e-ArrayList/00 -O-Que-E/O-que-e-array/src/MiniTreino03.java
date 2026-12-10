import java.util.Scanner;

public class MiniTreino03 {
    public static void main(String[] args) {

        /*🏋️ Atividade 3: Aprovado ou reprovado
        Crie um array double[] com 6 notas. Pode ser digitado pelo usuário ou fixo, como {9, 4, 7, 5.5, 10, 6.9}.
        Para cada nota, mostre se o aluno foi Aprovado (nota maior ou igual a 7) ou Reprovado (nota menor que 7).
        */

        Scanner input = new Scanner(System.in);

        double[] notas = new double[6];

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a nota do aluno " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        int aprovados = 0;
        int reprovados = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 7) {
                System.out.println("Nota " + (i + 1) + ": " + notas[i] + " - Aprovado");
                aprovados++;
            }else if (notas[i] < 7) {
                System.out.println("Nota " + (i + 1) + ": " + notas[i] + " - Reprovado");
                reprovados++;
            }
        }

        System.out.println("\nAprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);

    }
}
