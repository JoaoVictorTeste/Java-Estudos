
import javax.swing.JOptionPane;

public class MiniTreino08 {
    public static void main(String[] args) {

        // CADASTRO DO CLIENTE
        String nome = JOptionPane.showInputDialog(
                "BEM-VINDO AO SABOR DO JOÃO! 🍔" +
                        "\n\nDigite seu nome:"
        );

        JOptionPane.showMessageDialog(null,
                "Olá, " + nome + "! Seja bem-vindo ao nosso restaurante! 😁"
        );

        // CARDÁPIO
        int opcao = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "CARDÁPIO DO RESTAURANTE 🍽️" +
                                "\n\n1 - Arroz com feijão 🍛" +
                                "\n2 - Feijoada 🥘" +
                                "\n3 - Hamburguer 🍔" +
                                "\n4 - Pizza 🍕" +
                                "\n\nDigite sua opção:"
                )
        );

        // ESCOLHA DO CLIENTE
        if (opcao == 1) {
            JOptionPane.showMessageDialog(null,
                    "Pedido confirmado, " + nome +
                            "!\nVocê escolheu Arroz com feijão 🍛"
            );

        } else if (opcao == 2) {
            JOptionPane.showMessageDialog(null,
                    "Pedido confirmado, " + nome +
                            "!\nVocê escolheu Feijoada 🥘"
            );

        } else if (opcao == 3) {
            JOptionPane.showMessageDialog(null,
                    "Pedido confirmado, " + nome +
                            "!\nVocê escolheu Hamburguer 🍔"
            );

        } else if (opcao == 4) {
            JOptionPane.showMessageDialog(null,
                    "Pedido confirmado, " + nome +
                            "!\nVocê escolheu Pizza 🍕"
            );

        } else {
            JOptionPane.showMessageDialog(null,
                    "Opção inválida! 😢\nEscolha uma opção de 1 a 4."
            );
        }

        JOptionPane.showMessageDialog(null,
                "Obrigado pela preferência, " + nome +
                        "!\nVolte sempre! ❤️"
        );
    }
}
