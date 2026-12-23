public class movimentacao {
    private String descricao;
    private double valor;
    private String categoria;
    private String tipo;

    public movimentacao(String descricao, double valor, String categoria, String tipo) {
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
        this.tipo = tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTipo() {
        return tipo;
    }

    public String exibir() {
        return "Descrição: \n" + descricao +
                "Valor: \n" + valor +
                "Categoria: \n" + categoria +
                "Tipo: \n" + tipo;

    }
}
