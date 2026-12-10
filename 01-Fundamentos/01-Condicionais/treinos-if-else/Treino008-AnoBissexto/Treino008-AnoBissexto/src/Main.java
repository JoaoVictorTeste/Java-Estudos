import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
            8. Ano bissexto
            Leia um ano e informe se ele é bissexto. Regra: é bissexto se for divisível por 4 e
            (não for divisível por 100 ou for divisível por 400).
        */
            Scanner input = new Scanner(System.in);


        System.out.println("Digita algum ano para saber se ele é bissexto: ");
        int ano = input.nextInt();

        boolean bissexto = (ano % 4 == 0) && (ano % 100 != 0  || ano % 400 == 0);

        if (bissexto){
            System.out.println("É Bissexto!");
        }else {
            System.out.println("Não é bissexto!");
        }
    }
}