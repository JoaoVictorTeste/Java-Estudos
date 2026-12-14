import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // CadastrarProduto
        ArrayList<CadastramentoDeProdutos> Produtos = new ArrayList<>();

        int opcao;

        do {
            String entrada = JOptionPane.showInputDialog("== CONTROLE DE ESTOQUE == \n" + "O QUE DESEJA? \n" +
                    "1 - CADASTRAR PRODUTO \n" +
                    "2 - LISTAR PRODUTOS CADASTRADOS \n" +
                    "3 - ENTRADA EM PRODUTOS \n" +
                    "4 - SAIDA EM PRODUTO \n" +
                    "0 - SAIR");
            opcao = Integer.parseInt(entrada);

            switch (opcao) {
                case 1:
                    String cadastroNome = JOptionPane.showInputDialog("Digita o nome do produto: ");
                    String cadastroDescricao = JOptionPane.showInputDialog("De uma breve Descrição do produto: ");
                    Double cadastroPreco = Double.valueOf(JOptionPane.showInputDialog("Qual valor do produto? (Sem o R$, somente o valor.)"));
                    int cadastroQuantidadeEstoque = Integer.parseInt(JOptionPane.showInputDialog("Informe a quantidade atual de estoque: "));

                    Produtos.add(new CadastramentoDeProdutos(cadastroNome, cadastroDescricao, cadastroPreco, cadastroQuantidadeEstoque));
                    break;
                case 2: {
                    // Listar produtos
                    if (Produtos.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado.");
                    }else {
                        String lista = "";

                        for (CadastramentoDeProdutos produtos : Produtos){
                            lista += produtos.exibir() + "\n\n";
                        }
                        JOptionPane.showMessageDialog(null, lista);
                    }
                    break;
                }
                case 3: {
                    // Entrada em produtos
                    String entradaNome = JOptionPane.showInputDialog("Digite o nome do produto que esteja cadastrado para da entrada: ");

                    CadastramentoDeProdutos produtosEncontrado = null;
                    for (CadastramentoDeProdutos p : Produtos){
                        if (p.getNome().equalsIgnoreCase(entradaNome)) {
                            produtosEncontrado = p;
                            break;
                        }
                    }
                    if (produtosEncontrado == null) {
                        JOptionPane.showMessageDialog(null, "Produto não cadastrado!");
                    }
                    else {
                        int entradaQuantidade = Integer.parseInt(
                                JOptionPane.showInputDialog("Quantidade de entrada: "));

                        produtosEncontrado.setQuantidadeDeEstoque(
                                produtosEncontrado.getQuantidadeDeEstoque() + entradaQuantidade);

                        JOptionPane.showMessageDialog(null, "Entrada registrada!✅");

                        int quer = JOptionPane.showConfirmDialog(null,
                                "Deseja alterar o preço do produto?",
                                "Alterar preço",
                                JOptionPane.YES_NO_OPTION);
                        if (quer == JOptionPane.YES_OPTION) {
                            String novoPrecoTexto = JOptionPane.showInputDialog("Novo preço: ");
                            double novoPreco = Double.parseDouble(novoPrecoTexto.replace(",", "."));

                            produtosEncontrado.setPrice(novoPreco);
                            JOptionPane.showMessageDialog(null, "Preço atualizado!✅");
                        }
                    }
                    break;
                }
                case 4: {
                    // Saida em produto
                    String saidaNome = JOptionPane.showInputDialog("Digite o nome do produto que esteja da baixa: ");

                    CadastramentoDeProdutos produtosEncontrado = null;
                    for (CadastramentoDeProdutos p : Produtos){
                        if (p.getNome().equalsIgnoreCase(saidaNome)) {
                            produtosEncontrado = p;
                            break;
                        }
                    }
                    if (produtosEncontrado == null) {
                        JOptionPane.showMessageDialog(null, "Produto não cadastrado!");
                    } else {
                        int quantidadeBaixa  = Integer.parseInt(
                                JOptionPane.showInputDialog("Quantidade para da baixa: "));
                        if (quantidadeBaixa <= 0){
                            JOptionPane.showMessageDialog(null, "Informe um valor maior que zero.");
                        } else if (quantidadeBaixa > produtosEncontrado.getQuantidadeDeEstoque()) {
                            JOptionPane.showMessageDialog(null, "Estoque insuficiente! Disponível: "
                                    + produtosEncontrado.getQuantidadeDeEstoque());
                        }else if (produtosEncontrado.estoqueBaixo()) {
                            JOptionPane.showMessageDialog(null,
                                    "ATENÇÃO: estoque baixo! Restam "
                                            + produtosEncontrado.getQuantidadeDeEstoque() + " unidades.");
                        } else {
                            int novoEstoque = produtosEncontrado.getQuantidadeDeEstoque() - quantidadeBaixa;
                            produtosEncontrado.setQuantidadeDeEstoque(novoEstoque);
                            JOptionPane.showMessageDialog(null, "Baixa confirmada.✅");
                        }
                    }
                    break;
                }
                case 0: {
                    JOptionPane.showMessageDialog(null, "Saindo...");
                    break;
                }
                default:
                    JOptionPane.showMessageDialog(null, "Opção invalido!");
                    break;
            }
        } while (opcao != 0);
    }
}