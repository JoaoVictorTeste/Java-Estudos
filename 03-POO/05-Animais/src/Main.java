import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {

    // [3] A lista é do tipo da MÃE (Animal).
    // Guarda Cachorro e Gato juntos: os dois são Animal.
        ArrayList<Animal> lista = new ArrayList<>();

    // C - CRIAR e G - GUARDAR
        lista.add(new Cachorro("Rex", "Labrador"));
        lista.add(new Gato("Mia"));


    // [4] U - USAR: o mesmo comando para todos.
    // Não checo o tipo: cada objeto usa o seu fazerSom().
        for (Animal a : lista) {
            a.exibirDados();
        }
    }
}
