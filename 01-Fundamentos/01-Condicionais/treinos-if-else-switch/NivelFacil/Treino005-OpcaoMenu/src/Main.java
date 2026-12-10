import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* 5. Leia um caractere que representa uma opção de menu ('A', 'B' ou 'C') e use
        switch para exibir uma mensagem diferente para cada opção, e uma mensagem
        de "opção inválida" para qualquer outro caractere (default).
        */

        Scanner input = new Scanner(System.in);

        System.out.println("===Menu===");
        System.out.println("Opções: ");
        System.out.println("A");
        System.out.println("B");
        System.out.println("C");
        String opcao = input.nextLine().toUpperCase();;

        switch (opcao) {
            case "A":
                System.out.println("Voce escolheu opção A!");
                break;
            case "B":
                System.out.println("Voce escolheu opção B!");
                break;
            case "C":
                System.out.println("Voce escolheu opção C!");
                break;
            default:
                System.out.println("Opção invalida!");
                break;
        }
    }
}