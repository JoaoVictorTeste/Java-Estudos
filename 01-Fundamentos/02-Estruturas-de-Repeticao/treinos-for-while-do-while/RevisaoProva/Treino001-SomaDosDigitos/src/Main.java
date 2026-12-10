import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*Exercício 1: Soma dos dígitos até sobrar um só (intermediário)
          Peça um número inteiro positivo ao usuário. Usando while, some todos os seus dígitos.
          Se o resultado ainda tiver mais de um dígito, repita o processo até sobrar apenas um.
          Exemplo: 9875 → 9+8+7+5 = 29 → 2+9 = 11 → 1+1 = 2. Resultado: 2.
          Dica: use % 10 e // 10 para separar os dígitos.
         */

        Scanner input = new Scanner(System.in);

        System.out.println("Digite um inteiro: ");
        int num = input.nextInt();

        while (num > 9) {
            int soma = 0;
            while (num > 0) {
                soma += num % 10;
                num /= 10;
            }
            num = soma;
        }
        System.out.println("Resultado: " + num);
        input.close();
    }
}