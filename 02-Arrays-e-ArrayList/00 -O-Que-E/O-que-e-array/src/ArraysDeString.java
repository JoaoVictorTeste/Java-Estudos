import java.util.Scanner;

public class ArraysDeString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //Arrays De String
        // É igual ao array de int, so que guarda textos:

        String[] nomes = {"Ana", "João", "Maria"};

        System.out.println(nomes[0]); // Ana
        System.out.println(nomes.length); // 3

        // Com tamanho fixo:
        String[] nomess = new String[3];    // começa com null (vazio) em cada posição
        nomess[0] = "Ana";

        //Percorrendo com For:

        for (int i = 0; i < nomes.length; i++) {
            System.out.println("Nome " + (i + 1) + ": " + nomes[i]);
        }

        //Pegadinha nº 1: comparar texto com ==
        //Com números, você usa ==. Com String, não use: use .equals():

        /* String nome = "Ana";

        if (nome.equals("Ana")) {        // certo
            System.out.println("É a Ana!");
        }

        // if (nome == "Ana")            // errado, pode falhar
         */

        /*
        Pegadinha nº 2: ler texto com Scanner

        Para ler uma palavra, use next(). Para ler uma linha inteira (com espaços), use nextLine():

        String nome = input.nextLine();

        Se você usar nextLine() logo depois de nextInt(), ele pode “pular” a leitura, porque sobra um Enter no buffer.
        A solução é dar um input.nextLine(); extra para limpar:

        int idade = input.nextInt();
        input.nextLine();                 // limpa o Enter que sobrou
        String nome = input.nextLine();

        Você provavelmente vai esbarrar nisso amanhã, então já sabe a causa.
         */

        /*
        Métodos úteis de String
        String nome = "João";

        nome.length();            // 4 (quantidade de letras)
        nome.toUpperCase();       // "JOÃO"
        nome.toLowerCase();       // "joão"
        nome.equals("João");      // true
        nome.equalsIgnoreCase("joão"); // true (ignora maiúscula/minúscula)
         */
    }
}
