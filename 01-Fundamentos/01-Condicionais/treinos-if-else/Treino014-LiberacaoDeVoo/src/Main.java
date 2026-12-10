import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* 14. Liberação de voo (check-in)
            Leia o horário de chegada do passageiro no aeroporto (em minutos antes do voo) e
            se ele despachou bagagem (sim/não). Regras:
            Se chegou com menos de 30 minutos de antecedência, negar embarque
            Se despachou bagagem, exigir pelo menos 60 minutos de antecedência
            Se não despachou bagagem, os 30 minutos já bastam
          */

        Scanner input = new Scanner(System.in);

        System.out.println("Qual o nome do passageiro? ");
        String nomeDoPassageiro = input.nextLine();

        System.out.println("Qual horario de chegada em minutos antes do voo do " + nomeDoPassageiro + " ?");
        int horarioChegada = input.nextInt();

        System.out.println(nomeDoPassageiro + " Voce despachou as bagagem? ");
        System.out.println("1 - Sim");
        System.out.println("2 - Não");
        int opcao = input.nextInt();

        if (horarioChegada < 30) {
            System.out.println("Embarque negado!.");
        } else if (opcao == 1 && horarioChegada >= 60) {
            System.out.println("Voce despachou a bagagem com ao menos 60 minutos de antecedência!.");
        } else if (opcao == 2 && horarioChegada <= 30) {
            System.out.println("Os seus " + horarioChegada + " Já bastam.");
        }
    }
}
