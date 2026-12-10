import java.util.ArrayList;

public class Carrinho {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto p) {
        produtos.add(p);
    }

    public double calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPrice();
        }
        return total;
    }

    public void exibir() {
        if (produtos.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println((i + 1) + " - " + produtos.get(i).getNome()
                    + " - R$ " + produtos.get(i).getPrice());
        }
        System.out.println("TOTAL: R$ " + calcularTotal());
    }

    public boolean excluirItem(int numero) {
        if (numero >= 1 && numero <= produtos.size()) {
            produtos.remove(numero - 1);
            return true;
        }
        return false;
    }

    public boolean estaVazio() {
        return produtos.isEmpty();
    }
}