package pckInterfaces;

public interface ICombatente {

    String getNome();
    int getVidaAtual();
    int getVidaMaxima();
    int getDefesa();
    int getAtaque();
    void receberDano(int dano);
    boolean estaMorto();
}
