import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* 02- Leia o mês (1 a 12) usando switch para exibir a estação do ano correspondente
        no Brasil (verão, outono, inverno, primavera), considerando que vários meses
        caem na mesma estação (dica: pesquise sobre "fall-through" no switch, quando
        você não usa break entre cases parecidos).
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Informe um numero de 1 a 12 para saber qual estação do ano correspondente no brasil: ");
        int meses = input.nextInt();

        switch (meses) {
            case 12:
            case 1:
            case 2:
                System.out.println("Voce informou o mes " + meses + " então é verão a estação.");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Voce informou o mes " + meses + " então é Outono a estação.");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Voce informou o mes " + meses + " então é inverno a estação.");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Voce informou o mes " + meses + " então é Primavera a estação.");
                break;
                default:
                    System.out.println("Mês inválido!");
        }
    }
}