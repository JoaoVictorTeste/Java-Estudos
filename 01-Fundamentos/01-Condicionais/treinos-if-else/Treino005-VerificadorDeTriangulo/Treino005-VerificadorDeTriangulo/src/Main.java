import java.util.Scanner;

public class Main {
    public static void main(String[] args){
            /*
         5. Verificador de triângulo
        Leia três valores representando os lados de um triângulo e
        informe se eles realmente formam um triângulo válido (a soma de quaisquer dois lados deve ser maior que o terceiro).
             */
        Scanner input = new Scanner(System.in);


        System.out.println("Informe um valor do primeiro lado do triangulo: ");
        double ladoA = input.nextDouble();

        System.out.println("Informe um valor do segundo lado do triangulo: ");
        double ladoB = input.nextDouble();

        System.out.println("Informe um valor do terceiro lado do triangulo: ");
        double ladocC = input.nextDouble();

        if(ladoA + ladoB > ladocC && ladoA + ladocC > ladoB && ladoB + ladocC > ladoA){
            System.out.println("Forma um triângulo");
        } else {
            System.out.println("Não forma um triângulo");
        }
    }
}