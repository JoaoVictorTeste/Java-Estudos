
public class CadastroDePessoa {

    // Atributos da pessoa
    private String nome;
    private int idade;
    private String cpf;

    // Construtor: recebe os dados ao criar uma pessoa
    public CadastroDePessoa(String nome, int idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
    }

    // Retorna o nome
    public String getNome() {
        return nome;
    }

    // Altera o nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Retorna a idade
    public int getIdade() {
        return idade;
    }

    // Altera a idade
    public void setIdade(int idade) {
        this.idade = idade;
    }

    // Retorna o CPF
    public String getCpf() {
        return cpf;
    }

    // Altera o CPF
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
