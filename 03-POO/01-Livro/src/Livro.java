public class Livro {

    // 1. ATRIBUTOS
    private String titulo;
    private int paginas;
    private String curso;
    private String Pessoa;

    // 2. CONSTRUTOR
    public Livro(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = paginas;
    }

    // 3. GETTER
    public String getTitulo() {
        return titulo;
    }

    // 4. SETTER
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // 5. MÉTODO
    public void exibir() {
        System.out.println(titulo + " - " + paginas + " páginas");
    }
}
