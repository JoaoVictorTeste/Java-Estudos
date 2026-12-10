import java.util.ArrayList;

public class CadastramentoDeUsuarios {
    private ArrayList<CadastramentoDeUsuarios> usuarios = new ArrayList<>();

    public void cadastrarUsers(CadastramentoDeUsuarios cadastrado) {
        usuarios.add(cadastrado);
    }

    private String nome;
    private String email;
    private String senha;

    public CadastramentoDeUsuarios(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public String getSenha(){
        return senha;
    }


}
