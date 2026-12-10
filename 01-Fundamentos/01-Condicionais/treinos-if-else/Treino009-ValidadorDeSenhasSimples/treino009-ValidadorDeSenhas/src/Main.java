import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        /*
            9. Validador de senha simples
            Leia uma senha digitada (como String) e verifique se ela é "forte": deve ter pelo menos 8 caracteres.
            Se tiver menos, informe que é fraca; se tiver 8 ou mais, informe que é forte. (Dica: use .length() pra pegar o tamanho da String.)
        */

        Scanner input = new Scanner(System.in);

        System.out.println("Digite uma senha segura (Deve conter ao menos 8 caracteres):  ");
        String senha = input.nextLine();

        if (senha.length() < 8) {
            System.out.println("Senha fraca.");
        } else {
            System.out.println("Senha forte.");
        }
    }

    }
