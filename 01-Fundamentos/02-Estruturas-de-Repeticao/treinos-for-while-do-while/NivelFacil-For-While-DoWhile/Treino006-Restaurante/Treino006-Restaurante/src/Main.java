import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("SEJA BEM VINDO AO RESTAURANTE TOPBURGER!");

        System.out.println("Qual seu nome? ");
        String name = input.next();

        System.out.println("Qual seu endereço? ");
        String end = input.next();

        System.out.println("Seja Bem-Vindo " + name);

        System.out.println("MENU");
        System.out.println("CADÁRPIOS DISPONIVEIS: ");
        System.out.println("1 - Hambúrguer Comum");
        System.out.println("2 - X Bacon");
        System.out.println("3 - X EGG");
        System.out.println("4 - X Tudo");
        System.out.println("5 - Batata Frita (400grama)");
        System.out.println("6 - Cachorro quente");
        System.out.println("7 - Sair e Cancelar pedido.");
        int opcao = input.nextInt();

        switch (opcao){
            case 1:
                System.out.println("Voce escolheu o Hambúrguer Comum. Preço: R$16,90");
                break;
            case 2:
                System.out.println("Voce escolheu o X Bacon. Preço: R$24,90");
                break;
            case 3:
                System.out.println("Voce escolheu o X EGG. Preço: R$26,90");
                break;
            case 4:
                System.out.println("Voce escoheu o X Tudo. Preço: R$30,90");
                break;
            case 5:
                System.out.println("Voce escolheu Batata frita(400grama). Preço: R$14,90");
                break;
            case 6:
                System.out.println("Voce escolheu Cachorro quente. Preço: R$15,00 ");
                break;
            case 7:
                break;
            default:

                System.out.println("Vai querer fazer um adicional?  ");
                System.out.println("1 - sim");
                System.out.println("2 - não");
                int opcao2 = input.nextInt();

                if (opcao2 == 1){
                    System.out.println("OPÇÕES DO ADICIONAL: ");
                    System.out.println("BEBIDAS: ");
                    System.out.println("1 - Coca Cola 1 Litros");
                    System.out.println("2 - Guarana 1 Litros");
                    System.out.println("3 - Suco 500 Ml");
                    int opcao3 = input.nextInt();
                    System.out.println("Voce escolheu " + opcao3);
                }else {
                    break;
                }
        }
    }
}