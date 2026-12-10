import java.util.Scanner;

public class MiniTreino06 {
    static void main(String[] args) {
            /*🏋️ Atividade 6: Percorrendo nomes com while

            Crie o array String[] nomes = {"Ana", "João", "Maria", "Pedro"};.

            Mostre todos os nomes usando while (não use for).

            Exemplo de saída:

            Nome 1: Ana
            Nome 2: João
            Nome 3: Maria
            Nome 4: Pedro

            Dicas:

            Crie int i = 0; antes do while.
            A condição é i < nomes.length.
            Não esqueça o i++ dentro do loop, senão vira loop infinito.

             */
        Scanner input = new Scanner(System.in);

        String[] nomes = {"Ana", "João", "Maria", "Pedr o"};

        int i = 0;
        while (i < nomes.length){
            System.out.println("Nome " + (1 + i) + ": " + nomes[i]);
            i++;
        }
    }
}
