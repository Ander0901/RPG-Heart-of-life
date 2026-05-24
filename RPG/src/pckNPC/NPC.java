package pckNPC;

import pckInterfaces.ICombatente;

public abstract class NPC implements ICombatente {

    protected String nome;
    protected int vidaAtual;
    protected int vidaMaxima;
    protected int defesa;
    protected int ataque;

    private boolean sangrando;

    public NPC(String nome, int vidaMaxima, int defesa, int ataque) {
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.defesa = defesa;
        this.ataque = ataque;
        this.sangrando = false;
    }

    @Override
    public String getNome() { return nome; }

    public int getVida() { return vidaAtual; }

    @Override
    public int getVidaAtual() { return vidaAtual; }

    @Override
    public int getVidaMaxima() { return vidaMaxima; }

    @Override
    public int getDefesa() { return defesa; }

    @Override
    public int getAtaque() { return ataque; }

    public boolean estaSangrando() { return sangrando; }

    @Override
    public void receberDano(int dano) {
        vidaAtual -= dano;

        if (vidaAtual < 0) {
            vidaAtual = 0;
        }
    }

    public void setSangrando(boolean sangrando) {
        this.sangrando = sangrando;
    }

    @Override
    public boolean estaMorto() {
        return vidaAtual <= 0;
    }
}
