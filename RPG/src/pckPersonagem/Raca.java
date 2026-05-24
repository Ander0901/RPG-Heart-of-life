package pckPersonagem;

public abstract class Raca {

    protected String nome;
    protected int bonusForca;
    protected int bonusDestreza;
    protected int bonusInteligencia;

    public Raca(String nome, int f, int d, int i) {
        this.nome = nome;
        this.bonusForca = f;
        this.bonusDestreza = d;
        this.bonusInteligencia = i;
    }

    public int aplicarForca(int base) {
        return base + bonusForca;
    }

    public int aplicarDestreza(int base) {
        return base + bonusDestreza;
    }

    public int aplicarInteligencia(int base) {
        return base + bonusInteligencia;
    }

    public String getNome() {
        return nome;
    }
}
