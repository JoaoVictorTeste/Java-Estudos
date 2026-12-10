import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        /*Ex 3 — Desconto progressivo 🛒
            Crie um programa que peça o valor total de uma compra.
            Aplique as regras:
            Menor que R$100 → sem desconto
            De R$100 até R$500 → 10% de desconto
            Acima de R$500 → 20% de desconto
            No final, mostre:
            Valor original
            Valor do desconto
            Valor final */

        Scanner input = new Scanner(System.in);

        double valorProduto;
        double desconto10 = 0.10;
        double desconto20 = 0.20;

        System.out.println("Informe o valor Total da sua compra, para saber se tem desconto ou não: ");
        valorProduto = input.nextDouble();

        double valorTotalDesconto10 = valorProduto * desconto10;
        double valorTotalDesconto20 = valorProduto * desconto20;

        double valorFinalDesconto10 = valorProduto - valorTotalDesconto10;
        double valorFinalDesconto20 = valorProduto - valorTotalDesconto20;

        System.out.println("Seu valor padrão R$"+ valorProduto);

        if (valorProduto < 100){
            System.out.println("Sem desconto!");
        }
        else if (valorProduto > 500){
            System.out.println("Voce possui 20% de desconto!");
            System.out.println("Então fica R$"+ valorFinalDesconto20);
        } else {
            System.out.println("Voce possui 10% de desconto!");
            System.out.println("Então o valor com desconto fica R$"+ valorFinalDesconto10);

        }
}
}