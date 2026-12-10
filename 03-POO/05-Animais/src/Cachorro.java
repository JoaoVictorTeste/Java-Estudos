    // [2] extends = "Cachorro É UM tipo de Animal".
    // Herda nome, getNome() e exibirDados().
public class Cachorro extends Animal {
    // Atributo extra: só o Cachorro tem raça.
    private String raca;


    public Cachorro(String nome, String raca) {
    // [2] super(...) manda o nome para o construtor da mãe.

    // Tem que ser a PRIMEIRA linha do construtor.
        super(nome);
        this.raca = raca;
    }

    // [2] @Override = reescrevo o método da mãe.
    // Nome e parâmetros iguais aos da mãe.
    @Override
    public String fazerSom() {
        return "Au au (raça: " + raca + ")";
    }
}
