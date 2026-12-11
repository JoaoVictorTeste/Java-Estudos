import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static double calcularTotalFolha(ArrayList<Colaborador> lista) {
        double total = 0;
        for (Colaborador c : lista) {
            total += c.calcularSalarioFinal();
        }
        return total;
    }

    public static double calcularMedia(ArrayList<Colaborador> lista) {
        return calcularTotalFolha(lista) / lista.size();
    }

    public static void exibirResumo(ArrayList<Colaborador> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum colaborador cadastrado.");
            return;
        }
        System.out.println("===== RESUMO DA FOLHA =====");
        System.out.println("Quantidade de colaboradores: " + lista.size());
        System.out.println("Total da folha: " + Colaborador.formatar(calcularTotalFolha(lista)));
        System.out.println("Média salarial: " + Colaborador.formatar(calcularMedia(lista)));
    }

    public static void main(String[] args) {
        ArrayList<Colaborador> lista = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("===MENU===");
            System.out.println("==OPÇÕES==");
            System.out.println("1 - Cadastrar Colaborador Padrão");
            System.out.println("2 - Cadastrar Colaborador Comissionado");
            System.out.println("3 - Cadastrar Colaborador Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("5 - Exibir Resumo da Folha");
            System.out.println("0 - Sair");
            opcao = input.nextInt();
            switch (opcao) {
                case 1: {
                    System.out.print("Matrícula: ");
                    int matricula = input.nextInt();
                    input.nextLine();

                    System.out.print("Nome: ");
                    String nome = input.nextLine();

                    ColaboradorPadrao c = new ColaboradorPadrao(matricula, nome);
                    lista.add(c);

                    System.out.println("Cadastrado!");
                    break;
                }
                case 2: {
                    System.out.print("Matrícula: ");
                    int matricula = input.nextInt();
                    input.nextLine();

                    System.out.print("Nome: ");
                    String nome = input.nextLine();

                    System.out.print("Valor de vendas: ");
                    double valorVendas = input.nextDouble();

                    System.out.print("Percentual de comissão (ex: 10): ");
                    double percentual = input.nextDouble();

                    Colaborador colab = new ColaboradorComissionado(matricula, nome, valorVendas, percentual);
                    lista.add(colab);

                    System.out.println("Cadastrado!");
                    break;
                }
                case 3: {
                    System.out.print("Matrícula: ");
                    int matricula = input.nextInt();
                    input.nextLine();

                    System.out.print("Nome: ");
                    String nome = input.nextLine();

                    System.out.print("Quantidade de peças: ");
                    int quantidadePecas = input.nextInt();

                    System.out.print("Valor por peça: ");
                    double valorPorPeca = input.nextDouble();

                    Colaborador colab = new ColaboradorProducao(matricula, nome, quantidadePecas, valorPorPeca);
                    lista.add(colab);

                    System.out.println("Cadastrado!");
                    break;
                }
                case 4: {
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum colaborador cadastrado.");
                    }
                    for (Colaborador x : lista) {
                        x.exibirDados();
                    }
                    break;
                }
                case 5: {
                    exibirResumo(lista);
                    break;
                }
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
} 