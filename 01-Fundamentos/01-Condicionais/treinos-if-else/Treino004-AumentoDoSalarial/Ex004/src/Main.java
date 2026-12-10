import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        /* EX 04: Aumento do salarial

        Crie um programa que peça:
        Nome do funcionário
        Salário atual
        Aplique o aumento conforme o salário:
        Até R$1.500 → 15% de aumento
        De R$1.501 até R$3.000 → 10% de aumento
        Acima de R$3.000 → 5% de aumento
        No final, mostre:
        Nome do funcionário
        Salário antigo
        Porcentagem de aumento
        Novo salário
      */

        Scanner input = new Scanner(System.in);

        String nomeFuncionario;
        double salarioAtual;

        System.out.println("Digite o nome do funcionario: ");
        nomeFuncionario = input.nextLine();

        System.out.println("Digite seu salario atual: R$");
        salarioAtual = input.nextDouble();

        double aumento15 = 0.15;
        double aumento10 = 0.10;
        double aumento05 = 0.05;

        double aumentoFinal15 = aumento15 * salarioAtual;
        double aumentoFinal10 = aumento10 * salarioAtual;
        double aumentoFinal05 = aumento05 * salarioAtual;

        double salarioFinal15 = aumentoFinal15 + salarioAtual;
        double salarioFinal10 = aumentoFinal10 + salarioAtual;
        double salarioFinal05 = aumentoFinal05 + salarioAtual;

        System.out.println("Nome do funcionario: " + nomeFuncionario);
        System.out.println("Salario antigo R$" + salarioAtual);

        if(salarioAtual < 1500){
            System.out.println("Voce tem direito a 15% de aumento!");
            System.out.println("Novo salario R$" + salarioFinal15 );
        } else if (salarioAtual >= 1501) {
            System.out.println("Voce tem direito a 10% de aumento!");
            System.out.println("Novo salario R$" + salarioFinal10 );
        }else if (salarioAtual > 3000){
            System.out.println("voce tem direito a 5% de aumento");
            System.out.println("Novo salario R$" + salarioFinal05);
        }



    }
}