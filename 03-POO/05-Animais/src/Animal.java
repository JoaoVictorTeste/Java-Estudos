public class Animal {
    // [1] A mãe guarda os dados que TODOS os animais têm.
    // private = encapsulamento: só esta classe mexe direto.
    private String nome;

   public Animal(String nome){
       this.nome = nome;
   }

    // getter: o nome é private, as filhas leem por aqui.
    public String getNome(){
       return nome;
   }

    // [1] Método da mãe: devolve um som padrão.
    // Equivale ao calcularSalarioFinal() do trabalho.
    public String fazerSom() {
        return "...";
    }
    // [4] Chama fazerSom(). Se o objeto é Cachorro, roda o do
    // Cachorro. Se é Gato, roda o do Gato = polimorfismo.
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Som: " + fazerSom());
        System.out.println("---------------");
    }
}