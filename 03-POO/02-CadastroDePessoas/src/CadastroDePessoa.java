public class CadastroDePessoa {
    private String nome;
    private int idade;
    private String cpf;

    public CadastroDePessoa(String nome, int idade, String cpf){
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }

    public String getNome(){
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void exibir(){
        System.out.println("Prazer em te conhecer " + nome + ", sua idade é " + idade + " anos.");
    }
}


