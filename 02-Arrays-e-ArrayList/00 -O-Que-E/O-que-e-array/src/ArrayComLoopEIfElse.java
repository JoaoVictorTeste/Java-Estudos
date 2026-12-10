public class ArrayComLoopEIfElse {
    public static void main(String[] args) {

        // Array + loop + if/else
        int[] idades = {15, 22, 17, 30};

        for (int i = 0; i < idades.length; i++) {
            if (idades[i] >= 18) {
                System.out.println(idades[i] + " é maior de idade");
            } else {
                System.out.println(idades[i] + " é menor de idade");
            }
        }

        /*
        Rodando isso, daria:
         15 é menor de idade
         22 é maior de idade
         17 é menor de idade
         30 é maior de idade
         */

        // Array Com posições

        int[] temp = new int[6];

        //Isso significa: “crie um array de int com 6 posições”. O número entre colchetes é o tamanho, não um valor.

        /*
        O que tem dentro de um array novo?
        O Java coloca um valor padrão em cada posição:

        Tipo	         Valor padrão
        int	                 0
        double          	0.0
        boolean	           false
        String	        null (nada)

        */

        // Preenchendo o array

        // Você coloca os valores posição por posição:

        /* java
        int[] temp = new int[6];

        temp[0] = 25;
        temp[1] = 30;
        temp[2] = 28;
        temp[3] = 22;
        temp[4] = 31;
        temp[5] = 27;   // última posição (tamanho 6 → índices de 0 a 5)

        Ou, de um jeito melhor, com um loop:

        java
        for (int i = 0; i < temp.length; i++) {
            temp[i] = i * 10;   // 0, 10, 20, 30, 40, 50
        }
        */

    }
}