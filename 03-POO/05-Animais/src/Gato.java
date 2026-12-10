// Igual ao ColaboradorPadrao: sem atributo novo,
// mas ainda precisa do extends e do super(...).
public class Gato extends Animal {
    public Gato(String nome) {
        super(nome);
    }
    @Override
    public String fazerSom() {
        return "Miau";

    }
}