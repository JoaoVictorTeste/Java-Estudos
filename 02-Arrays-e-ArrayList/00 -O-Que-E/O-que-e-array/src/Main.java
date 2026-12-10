public class Main {
    public static void main(String[] args) {
      /*  O que é um array ?
        Um array é uma “fileira de caixinhas numeradas”que guarda vários valores do mesmo tipo com um único nome.
        Sem array, para guardar 5 notas você faria 5 variáveis(nota1, nota2...).Com array, é uma só:
     */

        // Exemplo 01
        //  int[] notas = {8, 5, 10, 7, 4};

        //Cada caixinha tem um número, chamado índice, e ele começa em 0, não em 1:
        // Índice	0	1	2	3	4
        // Valor	8	5	10	7	4

        // Como Usar?

        int[] notas = {8, 5, 10, 7, 4}; // Criar o array com valores

        System.out.println(notas[0]); // pegar o 1º valor → 8
        System.out.println(notas[2]); // pegar o 3º valor → 10

        notas[1] = 9;  // trocar o valor da posição 1 (de 5 para 9)

        System.out.println(notas.length); // tamanho do array → 5

        /*
        Dois cuidados que todo iniciante enfrenta:
        O último índice é length - 1. Neste array, o último é notas[4].
        Se você tentar notas[5], dá erro (ArrayIndexOutOfBoundsException).
        O array só guarda um tipo: int[] guarda números inteiros,
        String[] guarda textos, double[] guarda números com vírgula.
        */

        // Array + loop (For)
        // Para passar por todas as posições, use o for:

        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }

        /* Lendo em português: “começa o i em 0;
          enquanto i for menor que o tamanho, repete;
          a cada volta soma 1 no i”. O i é o índice, então notas[i] pega uma caixinha por volta.
        */

        //Continua no ArrayComLoopEIfElse

    }
}