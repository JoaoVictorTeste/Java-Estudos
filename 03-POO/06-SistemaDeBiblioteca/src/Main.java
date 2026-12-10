import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<CadastramentoDeLivros> livrosCadastrados = new ArrayList<>();


        // CADASTRAR PESSOAS:
        ArrayList<CadastramentoDeUsuarios> Pessoas = new ArrayList<>();
        Pessoas.add(new CadastramentoDeUsuarios("", "@gmail", ""));

        int opcaoMenu;

        do {
            String entrada = JOptionPane.showInputDialog(
                    "=== BEM VINDO A BIBLIOTECA DO JOÃO!! ===\n" +
                            "MENU\n" +
                            "1 - Cadastrar Usuario.\n" +
                            "2 - Login.\n" +
                            "0 - Sair.");

            opcaoMenu = Integer.parseInt(entrada);

            switch (opcaoMenu) {
                case 1: {
                    String cadastramentoNome = JOptionPane.showInputDialog("Nome: ");
                    String cadastramentoEmail = JOptionPane.showInputDialog("Email: ");
                    String cadastramentoSenha = JOptionPane.showInputDialog("Senha: ");

                    Pessoas.add(new CadastramentoDeUsuarios(cadastramentoNome, cadastramentoEmail, cadastramentoSenha));
                    JOptionPane.showMessageDialog(null, "Conta criada com sucesso!");
                    break;
                }
                case 2: {
                    String loginEmail = JOptionPane.showInputDialog("Email: ");
                    String loginSenha = JOptionPane.showInputDialog("Senha: ");

                    CadastramentoDeUsuarios usuarioLogado = null;
                    for (CadastramentoDeUsuarios p : Pessoas) {
                        if (p.getEmail().equals(loginEmail) && p.getSenha().equals(loginSenha)) {
                            usuarioLogado = p;
                            break;
                        }
                    }

                    if (usuarioLogado != null) {
                        JOptionPane.showMessageDialog(null, "OLÁ " + usuarioLogado.getNome());

                        int opcaoBiblioteca;
                        do {
                            String entradaBib = JOptionPane.showInputDialog(
                                    "MENU\n" +
                                            "1 - Cadastrar Livro.\n" +
                                            "2 - Listar livros Cadastrados.\n" +
                                            "3 - Emprestar.\n" +
                                            "4 - Devolver Livros.\n" +
                                            "0 - Sair");

                            opcaoBiblioteca = Integer.parseInt(entradaBib);

                            switch (opcaoBiblioteca) {
                                //Cadastrar os livros!
                                case 1: {
                                    String cadastrarNomeDoLivro = JOptionPane.showInputDialog("Nome do livro: ");
                                    int cadastrarQuantidadeDePaginas = Integer.parseInt(JOptionPane.showInputDialog("Quantas paginas?: "));
                                    String cadastrarAutorDoLivro = JOptionPane.showInputDialog("Qual Autor?: ");
                                    String cadastrarTipoDoLivro = JOptionPane.showInputDialog("Qual o tipo do livro?: (Exemplo: Romance, ação...)");

                                    livrosCadastrados.add(new CadastramentoDeLivros(cadastrarNomeDoLivro, cadastrarQuantidadeDePaginas, cadastrarAutorDoLivro, cadastrarTipoDoLivro));

                                    JOptionPane.showMessageDialog(null, "Livro Cadastrado!✅");

                                    break;
                                }
                                case 2: {
                                    //Listar os livros cadastrados!
                                    if (livrosCadastrados.isEmpty()) {
                                        JOptionPane.showMessageDialog(null, "Nenhum livro cadastrado.");
                                    } else {
                                        String lista = "";

                                        for (CadastramentoDeLivros livro : livrosCadastrados) {
                                            lista += livro.exibir() + "\n\n";
                                        }

                                        JOptionPane.showMessageDialog(null, lista);
                                    }
                                    break;
                                }
                                case 3: {
                                    String nomeBusca = JOptionPane.showInputDialog("Qual nome do livro: ");

                                    CadastramentoDeLivros livroEncontrado = null;

                                    for (CadastramentoDeLivros livro : livrosCadastrados) {
                                        if (livro.getNomeDolivro().equalsIgnoreCase(nomeBusca)) {
                                            livroEncontrado = livro;
                                            break;
                                        }
                                    }
                                    if (livroEncontrado == null) {
                                        JOptionPane.showMessageDialog(null, "Livro não encontrado.");
                                    } else if (livroEncontrado.isEmprestado()) {
                                        JOptionPane.showMessageDialog(null, "Esse livro já está emprestado.");
                                    } else {
                                        livroEncontrado.setEmprestado(true);
                                        JOptionPane.showMessageDialog(null, "Livro emprestado!✅");
                                    }
                                    break;
                                }
                                case 4: {
                                    String nomeDevolucao = JOptionPane.showInputDialog("Nome do livro para devolver: ");

                                    CadastramentoDeLivros livroEncontrado = null;
                                    for (CadastramentoDeLivros livro : livrosCadastrados){
                                        if (livro.getNomeDolivro().equalsIgnoreCase(nomeDevolucao)){
                                            livroEncontrado = livro;
                                            break;
                                        }
                                    }

                                    if (livroEncontrado == null){
                                        JOptionPane.showMessageDialog(null, "Livro não encontrado.");
                                    } else if (!livroEncontrado.isEmprestado()) {
                                        JOptionPane.showMessageDialog(null, "Esse livro já está disponível.");
                                    } else {
                                        livroEncontrado.setEmprestado(false);
                                        JOptionPane.showMessageDialog(null, "Livro devolvido!✅");
                                    }
                                    break;
                                }
                            }
                        } while (opcaoBiblioteca != 0);

                    } else {
                        JOptionPane.showMessageDialog(null, "Email ou senha incorretos.");
                    }
                    break;
                }
                case 0:
                    JOptionPane.showMessageDialog(null, "Encerrando...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        } while (opcaoMenu != 0);
    }
}