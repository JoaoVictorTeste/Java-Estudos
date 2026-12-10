import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Carrinho carrinho = new Carrinho();

        // CADASTRAR PESSOAS:
        ArrayList<Clientes> Pessoas = new ArrayList<>();
        Pessoas.add(new Clientes("", "", "@gmail", ""));


        // PRODUTOS:
        // MONITORES
        ArrayList<Produto> monitores = new ArrayList<>();
        monitores.add(new Produto("MONITOR AOC 120HZ - 22 POLEGADAS", 720.90));
        monitores.add(new Produto("MONITOR MANCER 144HZ - 19 POLEGADAS", 850.90));
        monitores.add(new Produto("MONITOR STRONG TECH 180HZ - 20 POLEGADAS", 999.90));

        // MOUSE
        ArrayList<Produto> mouses = new ArrayList<>();
        mouses.add(new Produto("MOUSE REDRAGON COBRA - 14000 DPI", 320.00));
        mouses.add(new Produto("MOUSE ATTACK SHARK PRO - 9000 DPI", 250.00));
        mouses.add(new Produto("MOUSE DARMOSHARK M3 - 15000 DPI", 390.00));
        mouses.add(new Produto("MOUSE SEM FIO LOGITECH G PRO - 5000 DPI", 499.00));

        // TECLADO
        ArrayList<Produto> teclados = new ArrayList<>();
        teclados.add(new Produto("TECLADO GAMER REDRAGON KUMARA K552", 189.90));
        teclados.add(new Produto("TECLADO MECÂNICO LOGITECH G PRO", 549.90));
        teclados.add(new Produto("TECLADO GAMER HYPERX ALLOY ORIGINS", 399.90));
        teclados.add(new Produto("TECLADO MECÂNICO RAZER BLACKWIDOW V3", 479.90));

        // CADEIRA
        ArrayList<Produto> cadeiras = new ArrayList<>();
        cadeiras.add(new Produto("CADEIRA GAMER RAZER ISKUR V2", 1899.00));
        cadeiras.add(new Produto("CADEIRA GAMER REDRAGON CASSANDRA", 1249.00));
        cadeiras.add(new Produto("CADEIRA GAMER DXRACER FORMULA SERIES", 2399.00));

        boolean logado = false;
        int opcaoInicial = 0;
        Clientes clienteLogado = null;

        do {
            System.out.println("===SEJA BEM VINDO A LOJA GAMER===");
            System.out.println("VAMOS INICIAR COM SEU LOGIN/REGISTER.");
            System.out.println("===MENU===");
            System.out.println("1 - login");
            System.out.println("2 - Registrar");
            System.out.println("0 - Sair");

            opcaoInicial = input.nextInt();
            input.nextLine();

            switch (opcaoInicial) {
                case 1: {

                    System.out.println("Email: ");
                    String emailLogin = input.nextLine();

                    System.out.println("Senha: ");
                    String senhaLogin = input.nextLine();

                    boolean encontrou = false;
                    for (Clientes c : Pessoas) {
                        if (c.getEmail().equals(emailLogin) && c.getSenha().equals(senhaLogin)) {
                            c.mostrarLogin();
                            encontrou = true;
                            logado = true;
                            clienteLogado = c;
                            break;
                        }
                    }

                    if (!encontrou) {
                        System.out.println("Email ou senha incorretos!");
                    }

                    break;
                }
                case 2: {
                    System.out.println("=== REGISTRAR CONTA ===");
                    System.out.println("Informe seu nome completo: ");
                    String nome = input.nextLine();

                    System.out.println("Informe seu CPF: ");
                    String cpf = input.nextLine();

                    System.out.println("Informe um email: ");
                    String email = input.nextLine();

                    System.out.println("Criar uma senha: ");
                    String senha = input.nextLine();

                    Pessoas.add(new Clientes(nome, cpf, email, senha));
                    System.out.println("Conta criada com sucesso!");

                    break;
                }
            }

        } while (opcaoInicial != 0 && !logado);


        int opcao;
        if (logado) {
            do {
                String primeiroNome = clienteLogado.getNome().split(" ")[0];
                System.out.println("==SEJA BEM VINDO " + primeiroNome + " A LOJA GAMER==");
                System.out.println("PRODUTOS DISPONIVEIS: ");
                System.out.println("1 - Pc gamer");
                System.out.println("2 - Monitor");
                System.out.println("3 - Mouse gamer");
                System.out.println("4 - Teclado gamer");
                System.out.println("5 - Cadeira gamer");
                System.out.println("6 - Listar carrinho");
                System.out.println("7 - Apagar itens do carrinho");
                System.out.println("0 - Sair");
                System.out.println("Qual produto deseja?: ");
                opcao = input.nextInt();

                switch (opcao) {
                    case 1: {
                        System.out.println("VOCE ESCOLHEU 1 - PC GAMER");
                        System.out.println(" 1 - PC GAMER INTEL");
                        System.out.println(" 2 - PC GAMER RYZEN");
                        System.out.println("Qual voce deseja?: ");
                        int opcaoPcGamer = input.nextInt();

                        if (opcaoPcGamer == 1) {
                            Produto pcIntel = new Produto("PC Gamer Intel", 8160.0);

                            System.out.println("===== " + pcIntel.getNome() + " =====");
                            System.out.println("Processador: Intel Core i5-14400F - R$ 1.110,00");
                            System.out.println("Placa de video: RTX 5060 Ti 16 GB - R$ 3.600,00");
                            System.out.println("Placa-mae: B760M DDR5 - R$ 800,00");
                            System.out.println("Memoria RAM: 32 GB DDR5 - R$ 1.500,00");
                            System.out.println("SSD NVMe 1 TB - R$ 500,00");
                            System.out.println("Fonte 650 W - R$ 350,00");
                            System.out.println("Gabinete - R$ 300,00");
                            System.out.println("TOTAL: R$ " + pcIntel.getPrice());

                            perguntarEAdicionar(input, carrinho, pcIntel);

                        } else if (opcaoPcGamer == 2) {
                            Produto pcRyzen = new Produto("PC Gamer Ryzen", 7200.0);

                            System.out.println("===== " + pcRyzen.getNome() + " =====");
                            System.out.println("Processador: AMD Ryzen 5 7600 - R$ 900,00");
                            System.out.println("Placa de video: RX 9060 XT 16 GB - R$ 2.800,00");
                            System.out.println("Placa-mae: B650M - R$ 900,00");
                            System.out.println("Memoria RAM: 32 GB DDR5 - R$ 1.500,00");
                            System.out.println("SSD NVMe 1 TB - R$ 500,00");
                            System.out.println("Fonte 650 W - R$ 350,00");
                            System.out.println("Gabinete - R$ 300,00");
                            System.out.println("TOTAL: R$ " + pcRyzen.getPrice());

                            perguntarEAdicionar(input, carrinho, pcRyzen);

                        } else {
                            System.out.println("Opção inválida.");
                        }
                        break;
                    }
                    case 2: {
                        System.out.println("VOCE ESCOLHEU 2 - MONITOR");
                        for (int i = 0; i < monitores.size(); i++) {
                            System.out.println(" " + (i + 1) + " - " + monitores.get(i).getNome());
                        }

                        System.out.println("Qual voce deseja?: ");
                        int opcaoMonitor = input.nextInt();

                        if (opcaoMonitor >= 1 && opcaoMonitor <= monitores.size()) {
                            Produto monitor = monitores.get(opcaoMonitor - 1);

                            System.out.println("===== " + monitor.getNome() + " =====");
                            System.out.println("Valor: R$ " + monitor.getPrice());

                            perguntarEAdicionar(input, carrinho, monitor);
                        } else {
                            System.out.println("Opção inválida.");
                        }
                        break;
                    }
                    case 3: {
                        System.out.println("VOCE ESCOLHEU 3 - MOUSES");
                        for (int i = 0; i < mouses.size(); i++) {
                            System.out.println(" " + (i + 1) + " - " + mouses.get(i).getNome());
                        }
                        System.out.println("Qual voce deseja?: ");
                        int opcaoMouse = input.nextInt();

                        if (opcaoMouse >= 1 && opcaoMouse <= mouses.size()) {
                            Produto mouseGamers = mouses.get(opcaoMouse - 1);

                            System.out.println("===== " + mouseGamers.getNome() + " =====");
                            System.out.println("Valor: R$ " + mouseGamers.getPrice());

                            perguntarEAdicionar(input, carrinho, mouseGamers);
                        } else {
                            System.out.println("Opção inválida.");
                        }
                        break;
                    }
                    case 4: {
                        System.out.println("VOCE ESCOLHEU 4 - TECLADOS");
                        for (int i = 0; i < teclados.size(); i++) {
                            System.out.println(" " + (i + 1) + " - " + teclados.get(i).getNome());
                        }
                        System.out.println("Qual voce deseja?: ");
                        int opcaoTeclado = input.nextInt();

                        if (opcaoTeclado >= 1 && opcaoTeclado <= teclados.size()) {
                            Produto tecladosGamers = teclados.get(opcaoTeclado - 1);

                            System.out.println("===== " + tecladosGamers.getNome() + " =====");
                            System.out.println("Valor: R$ " + tecladosGamers.getPrice());

                            perguntarEAdicionar(input, carrinho, tecladosGamers);
                        } else {
                            System.out.println("Opção invalida.");
                        }
                        break;
                    }
                    case 5: {
                        System.out.println("VOCE ESCOLHEU 5 - CADEIRA");
                        for (int i = 0; i < cadeiras.size(); i++) {
                            System.out.println(" " + (i + 1) + " - " + cadeiras.get(i).getNome());
                        }
                        System.out.println("Qual voce deseja? ");
                        int opcaoCadeira = input.nextInt();

                        if (opcaoCadeira >= 1 && opcaoCadeira <= cadeiras.size()) {
                            Produto cadeirasGamers = cadeiras.get(opcaoCadeira - 1);

                            System.out.println("==== " + cadeirasGamers.getNome() + " ====");
                            System.out.println("Valor: R$ " + cadeirasGamers.getPrice());

                            perguntarEAdicionar(input, carrinho, cadeirasGamers);
                        } else {
                            System.out.println("Opção invalida.");
                        }
                        break;
                    }
                    case 6: {
                        System.out.println("============================================");
                        System.out.println("PRODUTOS SELECIONADOS ATUALMENTE NO SEU CARRINHO: ");
                        carrinho.exibir();
                        System.out.println("============================================");
                        break;
                    }
                    case 7: {
                        if (carrinho.estaVazio()) {
                            System.out.println("Carrinho vazio.");
                            break;
                        }
                        carrinho.exibir();
                        System.out.println("Qual item deseja remover? ");
                        int numeroItem = input.nextInt();

                        if (carrinho.excluirItem(numeroItem)) {
                            System.out.println("Item removido. ✅");
                        } else {
                            System.out.println("Número invalido.");
                        }
                        break;
                    }
                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } while (opcao != 0);
        }

        System.out.println("===== SEU CARRINHO =====");
        carrinho.exibir();
    }

    public static void perguntarEAdicionar(Scanner input, Carrinho carrinho, Produto produto) {
        System.out.println("Deseja ficar com ele? (sim/nao)");
        String resposta = input.next();
        if (resposta.equalsIgnoreCase("sim")) {
            carrinho.adicionar(produto);
            System.out.println("Adicionado ao carrinho. ✅");
        }
    }

}