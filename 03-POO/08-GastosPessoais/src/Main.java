import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<movimentacao> movimentacoes = new ArrayList<>();

        int opcao;
        do {
            String entrada = JOptionPane.showInputDialog("MENU: \n" +
                    "1 - Registrar uma receita.\n" +
                    "2 - Registrar uma despesa.\n" +
                    "3 - Ver o saldo.\n" +
                    "4 - Ver o total por categoria.\n" +
                    "5 - Listar todas as movimentações.\n" +
                    "0 - Sair");
            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1: {
                    // DESCRIÇÃO: o que foi essa movimentação (texto livre, o nome da coisa)
                    String descricao = JOptionPane.showInputDialog("Qual foi a receita?: (exemplo, \"mercado\", \"Salario\", \"Uber\", \"Ecommerce\",\"Venda do notebook\"...");

                    double valor = Double.parseDouble(JOptionPane.showInputDialog("VALOR: "));

                    // CATEGORIA: o grupo onde essa movimentação se encaixa
                    String categoria = JOptionPane.showInputDialog("Qual categoria se encaixa? \"Alimentação\", \"Transporte\", \"Lazer\", \"Moradia\", \"Trabalho\"");

                    movimentacoes.add(new movimentacao(descricao, valor, categoria, "receita"));

                    JOptionPane.showMessageDialog(null, "Receita registrada!✅");
                    break;
                }
                case 2: {
                    String descricao = JOptionPane.showInputDialog("Qual foi a despesa? : (exemplo, \"mercado\", \"Salario\", \"Uber\", \"Netflix\",\"Venda do notebook\"...");

                    double valor = Double.parseDouble(JOptionPane.showInputDialog("VALOR: "));

                    // CATEGORIA: o grupo onde essa movimentação se encaixa
                    String categoria = JOptionPane.showInputDialog("Qual categoria se encaixa? \"Alimentação\", \"Transporte\", \"Lazer\", \"Moradia\", \"Trabalho\"");

                    movimentacoes.add(new movimentacao(descricao, valor, categoria, "despesa"));

                    JOptionPane.showMessageDialog(null, "Despesa  registrada!✅");
                    break;
                }
                case 3: {
                    //Ver o saldo
                    double saldo = 0;
                    for (movimentacao m : movimentacoes) {
                        if (m.getTipo().equalsIgnoreCase("receita")) {
                            saldo += m.getValor();
                        } else {
                            saldo -= m.getValor();
                        }
                    }
                    JOptionPane.showMessageDialog(null, "Seu saldo disponível: R$ " + saldo);
                    break;
                }
                case 4: {
                    //Ver o total por categoria.
                    String categoria = JOptionPane.showInputDialog("qual categoria voce dejesa ver? ");

                    double total = 0;
                    boolean encontrou = false;

                    for (movimentacao m : movimentacoes) {
                        if (m.getCategoria().equalsIgnoreCase(categoria) && m.getTipo().equalsIgnoreCase("despesa")) {
                            total += m.getValor();
                            encontrou = true;
                        }
                    }

                    if (encontrou) {
                        JOptionPane.showMessageDialog(null,
                                "Total gasto em " + categoria + ": R$ " + String.format("%.2f", total));
                    } else {
                        JOptionPane.showMessageDialog(null, "Nenhuma despesa nessa categoria.");
                    }

                    break;
                }
                case 5: {
                    //Listar todas as movimentações.
                    if (movimentacoes.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nenhuma movimentação cadastrada.");
                    } else {
                        String lista = "";
                        for (movimentacao m : movimentacoes) {
                            lista += m.getTipo() + " | " + m.getDescricao() + " | "
                                    + m.getCategoria() + " | R$ " + String.format("%.2f", m.getValor()) + "\n";
                        }
                        JOptionPane.showMessageDialog(null, lista);
                    }
                    break;
                }
                case 0: {
                    JOptionPane.showMessageDialog(null, "Saindo...");
                    break;
                }
                default:
                    JOptionPane.showMessageDialog(null, "Numero invalido.");
            }
        } while (opcao != 0);
    }
}
