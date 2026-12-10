
public class CadastramentoDeLivros {
    private String nomeDolivro;
    private int quantidadeDePaginas;
    private String autorDolivro;
    private String tipoDolivro;
    private boolean emprestado = false;

    public CadastramentoDeLivros(String nomeDolivro, int quantidadeDePaginas, String autorDolivro, String tipoDolivro){
        this.nomeDolivro = nomeDolivro;
        this.quantidadeDePaginas = quantidadeDePaginas;
        this.autorDolivro = autorDolivro;
        this.tipoDolivro = tipoDolivro;
    }

    public String getNomeDolivro(){
        return nomeDolivro;
    }

    public String getAutorDolivro(){
        return autorDolivro;
    }

    public int getQuantidadeDePaginas(){
        return quantidadeDePaginas;
    }

    public String getTipoDolivro(){
        return tipoDolivro;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    public void setEmprestado(boolean emprestado) {
        this.emprestado = emprestado;
    }

    public String exibir(){
        String status = emprestado ? "Emprestado" : "Disponível";
        return "Nome do livro: " + nomeDolivro + "\n" +
                "Autor: " + autorDolivro + "\n" +
                "Páginas: " + quantidadeDePaginas + "\n" +
                "Tipo: " + tipoDolivro + "\n" +
                "Status: " + status;
    }
}
