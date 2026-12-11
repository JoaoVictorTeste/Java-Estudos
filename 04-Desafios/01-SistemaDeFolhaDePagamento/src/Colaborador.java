import java.util.Locale;

public class Colaborador {

    public static final double SALARIO_BASE = 2000.00;

    private int matricula;
    private String nome;
    private double salarioBase;

    public Colaborador(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = SALARIO_BASE;
    }

    public int getMatricula(){
        return matricula;
    }

    public String getNome(){
        return nome;
    }

    public double getSalarioBase(){
        return  salarioBase;
    }

    public String getTipo(){
        return "Colaborador";
    }

    public String getNomeBeneficio(){
        return "";
    }

    public double calcularBeneficio() {
        return 0;
    }

    public double calcularSalarioFinal(){
        return  salarioBase;
    }

    public static String formatar(double valor){
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %,.2f", valor);
    }

    public void exibirDados(){
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + getTipo());
        System.out.println("Salário Base: " + formatar(salarioBase));
        System.out.println("=====================");

        if (!getNomeBeneficio().isEmpty()) {
            System.out.println(getNomeBeneficio() + ": " + formatar(calcularBeneficio()));
        }

        System.out.println("Salário Final: " + formatar(calcularSalarioFinal()));
        System.out.println("=====================");
    }

}