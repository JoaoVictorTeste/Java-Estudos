import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        /*6. Desconto por quantidade
           Uma loja oferece descontos de acordo com a quantidade de itens comprados:

        10 ou mais itens: 20% de desconto
        De 5 a 9 itens: 10% de desconto
        Menos de 5 itens: sem desconto

        Leia a quantidade de itens comprados e o valor de cada item. Calcule o valor total da compra e aplique o desconto correspondente.
        Ao final, exiba o valor total da compra já com o desconto.

        Exemplo
        Digite a quantidade de itens: 6
        Digite o valor de cada item: 50

        Valor total: R$ 300,00
        Desconto: 10%
        Valor final: R$ 270,00
                */

        Scanner input = new Scanner(System.in);

        double qtdItens;
        double valorCadaItens;

        System.out.println("Digite a quantidade de itens: ");
        qtdItens = input.nextDouble();

        System.out.println("Digite o valor de cada item: ");
        valorCadaItens = input.nextDouble();

        double valorAntesDosDescontos = qtdItens * valorCadaItens;
        System.out.println("O valor total: R$"+ valorAntesDosDescontos);

        if(qtdItens >= 10){
            double desconto20 = valorAntesDosDescontos * 0.20;
            double descontoTotal20 = valorAntesDosDescontos - desconto20;
            System.out.println("O ");
            System.out.println("Voce tem 20% de desconto." + "Seu valor ficou R$"+ descontoTotal20);
        } else if (qtdItens >= 5) {
            double desconto10 = valorAntesDosDescontos * 0.10;
            double descontoTotal10 = valorAntesDosDescontos - desconto10;
            System.out.println("Voce tem 20% de desconto." + "Seu valor ficou R$"+ descontoTotal10);
        }else {
            System.out.println("Sem desconto!");
        }

    }
}