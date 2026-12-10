import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*13. Elegibilidade para bolsa de estudos
        Leia a média das notas do aluno (0 a 10) e a renda familiar per capita. Regras:
        Se a média for menor que 7, negar ("Média insuficiente")
        Se a média for 7 ou mais, mas a renda per capita for maior que R$ 1.500, conceder
        bolsa parcial (50%)
        Se a renda per capita for R$ 1.500 ou menos (e média ok), conceder bolsa integral
        (100%)
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Qual a nota do aluno? ");
        int nota = input.nextInt();

        System.out.println("Qual a renda familiar per capita? ");
        double renda = input.nextDouble();

        double media = (nota + renda) / 2;

        if (media < 7){
            System.out.println("Média insuficiente!");
        }else if (media >= 7 && renda > 1500){
            System.out.println("Bolsa parcial concedida (50%)");
        }else {
            System.out.println("Bolsa integral concedida (100%)");
        }
    }
}