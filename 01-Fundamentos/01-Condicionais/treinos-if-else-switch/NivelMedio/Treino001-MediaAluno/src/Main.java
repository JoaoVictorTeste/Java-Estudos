import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* 1. Leia três notas de um aluno, calcule a média e, usando switch com o valor
        arredondado da média (ex: (int) media), exiba um conceito: 10-9 = "A", 8-7 = "B", 6-5
        = "C", abaixo disso = "D".
        */

        Scanner input = new Scanner(System.in);

        System.out.println("DIGITA A PRIMEIRA NOTA: ");
        double notaA = input.nextDouble();
        System.out.println("DIGITA A SEGUNDA NOTA: ");
        double notaB = input.nextDouble();
        System.out.println("DIGITA A TERCA NOTA: ");
        double notaC = input.nextDouble();

        double media = (notaA+notaB+notaC)/3;

        int mediaArredondada = (int) Math.round(media);

        System.out.println("Média: " + media);

        switch (mediaArredondada) {
            case 10:
            case 9:
                System.out.println("Conceito: A");
                break;
            case 8:
            case 7:
                System.out.println("Conceito: B");
                break;
            case 6:
            case 5:
                System.out.println("Conceito: C");
                break;
            default:
                System.out.println("Conceito: D");
                break;
        }
}
}