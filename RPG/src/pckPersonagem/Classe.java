package pckPersonagem;

public abstract class Classe {

    protected String nome;
    protected double multVida;
    protected double multMana;

    public Classe(String nome, double mv, double mm) {
        this.nome = nome;
        this.multVida = mv;
        this.multMana = mm;
    }

    public int calcularVida(int base) {
        return (int)(base * multVida);
    }

    public int calcularMana(int base) {
        return (int)(base * multMana);
    }

    public String getNome() {
        return nome;
    }
}
