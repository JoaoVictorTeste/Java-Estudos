import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        /* 12. Aprovação de seguro de carro
        Leia a idade do motorista e os anos de carteira de habilitação. Regras:
        Se a idade for menor que 18, negar ("Idade mínima não atingida")
        Se a idade for maior ou igual a 18, mas tiver menos de 2 anos de habilitação,
        aplicar uma taxa extra de risco (avise isso na mensagem)
        Se tiver 2 anos ou mais de habilitação, aprovar sem taxa extra
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Qual seu nome ?");
        String name = input.nextLine();

        System.out.println("Qual sua idade? ");
        int idade = input.nextInt();

        System.out.println("Qual sua categoria de habilitação? ");
        String categoria = input.nextLine();

        System.out.println("Quantos anos de carteira de habilitação voce tem na sua categoria " + categoria  + " ? ");
        int anosDeHabilitacao = input.nextInt();

        if (idade < 18){
            System.out.println("Idade mínima não atingida!");
        }else  if (idade >= 18 && anosDeHabilitacao < 2){
            System.out.println("Voce tem que pagar uma taxa extra de risco.");
        }else {
            System.out.println("Aprovado sem taxa extra.");
        }
    }
}