import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* 11 - Liberação de saque
        Leia o saldo em conta e o valor que a pessoa deseja sacar.
        Regras:
        Se o valor do saque for maior que o saldo, negar ("Saldo
        insuficiente")
        Se o valor for maior que R$ 2.000, exigir senha adicional
        (simule perguntando se a pessoa digitou a senha extra
        corretamente — pode usar String ou número fixo, tipo "1234")
        Se passar nas duas checagens, autorizar o saque
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Qual seu nome? ");
        String name = input.nextLine();

        System.out.println(name + " digite o saldo disponível em sua conta: ");
        double saldo = input.nextDouble();

        System.out.println("Digite o valor que deseja sacar: ");
        double saque = input.nextDouble();

        int senhaCorreta = 1234;

        if (saque > saldo) {
            System.out.println("Saldo insuficiente");
        }else if (saldo > 2000) {
            System.out.println("Digite sua senha para fazer a liberação: ");
            int senha = input.nextInt();

            if (senha == senhaCorreta) {
                System.out.println("Senha certa, acesso liberado!");
            }else {
                System.out.println("Senha incorreta, saque não autorizado.");
            }
        } else {
            System.out.println("Saque autorizado!");
        }
        }
    }