public class CadastramentoDeProdutos {
    private String nome;
    private String descricaoDoProduto;
    private double price;
    private int quantidadeDeEstoque;
    private static final int ESTOQUE_MINIMO = 5;

    public CadastramentoDeProdutos(String nome, String descricaoDoProduto, double price, int quantidadeDeEstoque){
        this.nome = nome;
        this.descricaoDoProduto = descricaoDoProduto;
        this.price = price;
        this.quantidadeDeEstoque = quantidadeDeEstoque;
    }

    public String getNome(){
        return nome;
    }

    public String getDescricaoDoProduto(){
        return descricaoDoProduto;
    }

    public double getPrice(){
        return price;
    }

    public int getQuantidadeDeEstoque(){
        return quantidadeDeEstoque;
    }

    public void setQuantidadeDeEstoque(int quantidadeDeEstoque) {
        this.quantidadeDeEstoque = quantidadeDeEstoque;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean estoqueBaixo() {
        return quantidadeDeEstoque <= ESTOQUE_MINIMO;
    }

    public String exibir(){
        String aviso = estoqueBaixo() ? "  ⚠ ESTOQUE BAIXO" : "";
        return "Nome: " + nome + "\n" +
                "Descrição: " + descricaoDoProduto + "\n" +
                "Preço: " + price + "\n" +
                "Quantidade atual: " + quantidadeDeEstoque + "\n";
    }
}
