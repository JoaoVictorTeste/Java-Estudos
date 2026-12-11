
import javax.swing.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Lista que vai armazenar as pessoas cadastradas
        ArrayList<CadastroDePessoa> pessoas = new ArrayList<>();

        int opcao = 0;

        // O menu continuará aparecendo enquanto a opção for diferente de 5
        do {

            opcao = Integer.parseInt(JOptionPane.showInputDialog(
                    "===== MENU =====\n" +
                            "1 - CADASTRAR\n" +
                            "2 - LISTAR\n" +
                            "3 - DELETAR\n" +
                            "4 - ATUALIZAR\n" +
                            "5 - SAIR"
            ));

            switch (opcao) {

                case 1:

                    // Recebe as informações da pessoa
                    String nome = JOptionPane.showInputDialog("Qual seu nome?");
                    int idade = Integer.parseInt(JOptionPane.showInputDialog("Qual sua idade?"));
                    String cpf = JOptionPane.showInputDialog("Qual seu CPF?");

                    // Cria um objeto com as informações recebidas
                    CadastroDePessoa pessoa = new CadastroDePessoa(nome, idade, cpf);

                    // Adiciona a pessoa na lista
                    pessoas.add(pessoa);

                    JOptionPane.showMessageDialog(null, "Pessoa cadastrada!");

                    break;

                case 2:

                    // Verifica se a lista está vazia
                    if (pessoas.isEmpty()) {

                        JOptionPane.showMessageDialog(null, "Nenhuma pessoa cadastrada!");

                    } else {

                        // Percorre a lista mostrando todas as pessoas
                        String lista = "";

                        for (CadastroDePessoa p : pessoas) {

                            lista += "Nome: " + p.getNome() + "\n";
                            lista += "Idade: " + p.getIdade() + "\n";
                            lista += "CPF: " + p.getCpf() + "\n\n";
                        }

                        JOptionPane.showMessageDialog(null, lista);
                    }

                    break;

                case 3:

                    // Recebe o CPF da pessoa que deseja excluir
                    String cpfDeletar = JOptionPane.showInputDialog("Digite o CPF para deletar:");

                    boolean encontrou = false;

                    // Percorre a lista procurando o CPF
                    for (int i = 0; i < pessoas.size(); i++) {

                        if (pessoas.get(i).getCpf().equals(cpfDeletar)) {

                            // Remove a pessoa encontrada
                            pessoas.remove(i);

                            encontrou = true;
                            break;
                        }
                    }

                    if (encontrou) {
                        JOptionPane.showMessageDialog(null, "Pessoa deletada!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Pessoa não encontrada!");
                    }

                    break;

                case 4:

                    // Recebe o CPF da pessoa que deseja atualizar
                    String cpfAtualizar = JOptionPane.showInputDialog("Digite o CPF para atualizar:");

                    boolean encontrouAtualizar = false;

                    // Procura a pessoa pelo CPF
                    for (CadastroDePessoa p : pessoas) {

                        if (p.getCpf().equals(cpfAtualizar)) {

                            // Recebe os novos dados
                            String novoNome = JOptionPane.showInputDialog("Novo nome:");
                            int novaIdade = Integer.parseInt(JOptionPane.showInputDialog("Nova idade:"));
                            String novoCpf = JOptionPane.showInputDialog("Novo CPF:");

                            // Atualiza as informações da pessoa
                            p.setNome(novoNome);
                            p.setIdade(novaIdade);
                            p.setCpf(novoCpf);

                            encontrouAtualizar = true;
                            break;
                        }
                    }

                    if (encontrouAtualizar) {
                        JOptionPane.showMessageDialog(null, "Cadastro atualizado!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Pessoa não encontrada!");
                    }

                    break;

                case 5:

                    JOptionPane.showMessageDialog(null, "Sistema encerrado!");

                    break;

                default:

                    JOptionPane.showMessageDialog(null, "Opção inválida!");

                    break;
            }

        } while (opcao != 5);
    }
}
