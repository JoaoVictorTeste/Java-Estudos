public class MiniTreino05 {
    public static void main(String[] args) {
        /*
        🏋️ Atividade 5: Pares e ímpares
        Use o array fixo {3, 8, 15, 22, 7, 10}.
        Para cada número, mostre se ele é par ou ímpar. No final, mostre quantos pares e quantos ímpares existem.
         */

        int[] numeros = {3, 8, 15, 22, 7, 10};

        int contadorPar = 0;
        int contadorImpar = 0;

       for (int i = 0; i < numeros.length; i++) {
         if (numeros[i] % 2 == 0) {
             System.out.println(numeros[i] + " é Par");
             contadorPar++;
         }else  {
             System.out.println(numeros[i] + " é Ímpar");
             contadorImpar++;
         }
       }
        System.out.println("Pares: " + contadorPar);
        System.out.println("Impares: " + contadorImpar);
    }
}
