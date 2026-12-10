    public class Main {
        static void main(String[] args) {
            Livro livro01 = new Livro("Dom Casmurro", 256);
            Livro livro02 = new Livro("O Cortiço", 180);

            // USAR o getter
            System.out.println(livro01.getTitulo());

            // USAR o setter
            livro01.setTitulo("Memórias Póstumas");

            // USAR o método
            livro01.exibir();
            livro02.exibir();
        }
    }