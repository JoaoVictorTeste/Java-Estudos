import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<CadastroDePessoa> pessoas = new ArrayList<>();


        int opcao = 0;
        do {
            opcao =
            Integer.parseInt(JOptionPane.showInputDialog("MENU" + "\n" +
                    "OPÇÕES: " + "\n" +
                    "1 - CADASTRAR" + "\n" +
                    "2 - LISTAR" + "\n" +
                    "3 - DELETAR" + "\n" +
                    "4 - ATUALIZAR" + "\n" +
                    "5 - SAIR"));

            switch (opcao) {
                case 1:
                    String nome = JOptionPane.showInputDialog("Qual seu nome?");
                    String textoIdade = JOptionPane.showInputDialog("Qual sua idade?");
                    int idade = Integer.parseInt(textoIdade);

                    String cpf = JOptionPane.showInputDialog("Qual seu cpf? ");
                    CadastroDePessoa p = new CadastroDePessoa(nome, idade, cpf);
                    pessoas.add(p);
                    JOptionPane.showMessageDialog(null, "Cadastrado!");
                    break;
                case 2:
                    lisya
            }

        } while (opcao != 5);
    }
}