import java.util.ArrayList;

public class Main {
 public static void main(String[] args) {

        Carro c1 = new Carro("Uno", 2020, 50);

     ArrayList<Carro> lista = new ArrayList<>();
     lista.add(c1);

        c1.exibir();


    }
}