import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*5. (for) Exiba todos os números pares entre 1 e 50*/


        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}