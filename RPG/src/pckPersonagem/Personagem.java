package pckPersonagem;

import pckInterfaces.ICombatente;

public class Personagem implements ICombatente {

    private String nome;
    private String genero;
    private Raca raca;
    private Classe classe;

    private int nivel;
    private int experiencia;

    private int forcaBase;
    private int destrezaBase;
    private int inteligenciaBase;

    private int forcaFinal;
    private int destrezaFinal;
    private int inteligenciaFinal;

    private int vidaAtual;
    private int manaAtual;

    public Personagem(String nome, String genero, Raca raca, Classe classe, int f, int d, int i) {
        this.nome = nome;
        this.genero = genero;
        this.raca = raca;
        this.classe = classe;

        this.nivel = 1;
        this.experiencia = 0;

        this.forcaBase = f;
        this.destrezaBase = d;
        this.inteligenciaBase = i;

        this.forcaFinal = raca.aplicarForca(f);
        this.destrezaFinal = raca.aplicarDestreza(d);
        this.inteligenciaFinal = raca.aplicarInteligencia(i);

        this.vidaAtual = calcularVida();
        this.manaAtual = calcularMana();
    }

    public String getNome() { return nome; }
    public String getGenero() { return genero; }
    public Raca getRaca() { return raca; }
    public Classe getClasse() { return classe; }

    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }

    public int getForcaBase() { return forcaBase; }
    public int getDestrezaBase() { return destrezaBase; }
    public int getInteligenciaBase() { return inteligenciaBase; }

    public int getForcaFinal() { return forcaFinal; }
    public int getDestrezaFinal() { return destrezaFinal; }
    public int getInteligenciaFinal() { return inteligenciaFinal; }

    public int calcularVida() {
        int base = 10 + destrezaFinal;
        return classe.calcularVida(base);
    }

    public int calcularMana() {
        int base = inteligenciaFinal;
        return classe.calcularMana(base);
    }

    @Override
    public int getVidaAtual() {
        return vidaAtual;
    }

    @Override
    public int getVidaMaxima() {
        return calcularVida();
    }

    @Override
    public int getDefesa() {
        return (8 * destrezaFinal) / 10;
    }

    @Override
    public int getAtaque() {
        return forcaFinal;
    }

    public int getManaAtual() {
        return manaAtual;
    }

    public void gastarMana(int valor) {
        manaAtual -= valor;

        if (manaAtual < 0) {
            manaAtual = 0;
        }
    }

    public boolean temMana(int valor) {
        return manaAtual >= valor;
    }

    @Override
    public void receberDano(int dano) {
        vidaAtual -= dano;

        if (vidaAtual < 0) {
            vidaAtual = 0;
        }
    }

    @Override
    public boolean estaMorto() {
        return vidaAtual <= 0;
    }

    public void ganharExperiencia(int valor) {
        experiencia += valor;

        while (experiencia >= experienciaParaUpar()) {
            experiencia -= experienciaParaUpar();
            subirNivel();
        }
    }

    private int experienciaParaUpar() {
        return nivel * 100;
    }

    private void subirNivel() {
        nivel++;
        vidaAtual = calcularVida();
        manaAtual = calcularMana();
    }

    public String mensagemNivel() {
        return "Você subiu para o nível " + nivel + "!\n" +
               "Vida e mana foram restauradas.";
    }
}
