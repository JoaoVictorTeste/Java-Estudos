import java.util.Scanner;

public class WhileEdoWhile {
    public static void main(String[] args) {
            /* 1. while e do while
            Quando usar for e quando usar while
            for: você sabe quantas vezes vai repetir. Exemplo: passar pelas 5 posições de um array.
            while: você repete até uma condição deixar de ser verdadeira, sem saber quantas voltas vão ser.
            Exemplo: pedir a senha até o usuário acertar.
             */
            Scanner input = new Scanner(System.in);
        //While

        int contador = 1;

        while (contador <= 3) {
            System.out.println("Volta " + contador);
            contador++;
        }

        /*
         A saída desse cod:
          Volta 1
          Volta 2
          Volta 3
        */

        //Do While
        int contador2 = 1;
        do {
            System.out.println("Volta " + contador2);
            contador2++;
        }while (contador2 <= 3);

        //A diferença é que o do while executa primeiro e testa depois.
        // Ele roda pelo menos uma vez, mesmo que a condição seja falsa.

        int x = 10;

        while (x < 5) {
            System.out.println("while rodou");   // NÃO aparece
        }

        do {
            System.out.println("do while rodou"); // aparece 1 vez
        } while (x < 5);

        // Exemplo real: Menu que repete

        int opcao;

        do {
            System.out.println("1 - Dizer oi");
            System.out.println("0 - Sair");
            opcao = input.nextInt();

            if (opcao == 1) {
                System.out.println("Oi!");
            }
        } while (opcao != 0);
    }
}
