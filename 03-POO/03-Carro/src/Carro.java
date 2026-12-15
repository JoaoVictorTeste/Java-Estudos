public class Carro {
    private String marca;
    private int ano;
    private int vel;

    public Carro(String marca, int ano, int vel){
        this.marca = marca;
        this.ano = ano;
        this.vel = vel;
    }

    public String getMarca(){
        return marca;
    }

    public int getAno(){
        return ano;
    }

    public int getVel(){
        return vel;
    }

    public void exibir(){
        System.out.println("A marca desse carro é " + marca + ".");
        System.out.println("O ano dele é " + ano + ".");
        System.out.println("Ele atingiu a velocidade de " + vel + "km/h.");
    }
}
