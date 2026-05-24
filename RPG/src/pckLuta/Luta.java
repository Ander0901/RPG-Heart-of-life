package pckLuta;

import java.util.Random;

import pckNPC.NPC;
import pckPersonagem.Personagem;

public class Luta {

    private Personagem jogador;
    private NPC inimigo;
    private int iniciativaJogador;
    private int iniciativaInimigo;

    private static Random random = new Random();

    public Luta(Personagem jogador, NPC inimigo) {
        this.jogador = jogador;
        this.inimigo = inimigo;
    }

    //NÚMERO ALEATÓRIO
    public static int rolar(int lados) {
        return random.nextInt(lados) + 1;
    }

    //D20
    public static int d20() {
        return rolar(20);
    }

    //INICIATIVA
    public String rolarIniciativa() {
        iniciativaJogador = d20();
        iniciativaInimigo = d20();

        String texto = "Você rolou iniciativa: " + iniciativaJogador + "\n" +
                       inimigo.getNome() + " rolou iniciativa: " + iniciativaInimigo + "\n\n";

        if (jogadorComeca()) {
            texto += "Você começa atacando!";
        } else {
            texto += inimigo.getNome() + " começa atacando!";
        }

        return texto;
    }

    public boolean jogadorComeca() {
        return iniciativaJogador >= iniciativaInimigo;
    }

    //ATAQUE INIMIGO
    public String ataqueInimigo() {
        int rolagem = d20();
        int defesaJogador = jogador.getDefesa();

        //ERRO CRÍTICO
        if (rolagem == 1) {
            int dano = 2;
            inimigo.receberDano(dano);

            return inimigo.getNome() + " tentou atacar.\n\n" +
                   "Rolagem: 1\n\n" +
                   "Falha crítica!\n" +
                   inimigo.getNome() + " se machuca ao atacar e recebe 2 de dano.";
        }

        //ACERTO CRÍTICO
        if (rolagem == 20) {
            int dano = inimigo.getAtaque() * 2;
            jogador.receberDano(dano);

            return inimigo.getNome() + " acerta um golpe brutal!\n\n" +
                   "Rolagem: 20\n" +
                   "Crítico!\n\n" +
                   "Dano causado: " + dano + "\n\n" +
                   "Sua vida: " + jogador.getVidaAtual() + "/" + jogador.calcularVida() +
                   textoMorteJogador();
        }

        //ACERTO
        if (rolagem >= defesaJogador) {
            int dano = inimigo.getAtaque();
            jogador.receberDano(dano);

            return inimigo.getNome() + " atacou você!\n\n" +
                   "Rolagem: " + rolagem + "\n" +
                   "Defesa necessária: " + defesaJogador + "\n\n" +
                   "Dano causado: " + dano + "\n\n" +
                   "Sua vida: " + jogador.getVidaAtual() + "/" + jogador.calcularVida() +
                   textoMorteJogador();
        }

        //ERRO
        return inimigo.getNome() + " tentou atacar você.\n\n" +
               "Rolagem: " + rolagem + "\n" +
               "Defesa necessária: " + defesaJogador + "\n\n" +
               inimigo.getNome() + " errou o ataque.";
    }

    //MAGO
    public String bolaDeFogo() {
        int custoMana = 5;

        if (!jogador.temMana(custoMana)) {
            return "Você tentou conjurar Bola de Fogo.\n\n" +
                   "Mana insuficiente.";
        }

        jogador.gastarMana(custoMana);

        int dano = jogador.getInteligenciaFinal() + 9;
        int rolagem = d20();

        //ERRO CRÍTICO
        if (rolagem == 1) {
            jogador.receberDano(2);

            return "Você tentou conjurar Bola de Fogo.\n\n" +
                   "Rolagem: 1\n\n" +
                   "Falha crítica!\n" +
                   "Você se queima ao lançar a magia e recebe 2 de dano.";
        }

        //ACERTO CRÍTICO
        if (rolagem == 20) {
            int crit = dano * 2;
            inimigo.receberDano(crit);

            return "Você conjura uma Bola de Fogo perfeita!\n\n" +
                   "Rolagem: 20\n" +
                   "Crítico!\n\n" +
                   "Dano causado: " + crit;
        }

        //ACERTO
        if (rolagem >= inimigo.getDefesa()) {
            inimigo.receberDano(dano);

            return "Você lança Bola de Fogo!\n\n" +
                   "Rolagem: " + rolagem + "\n" +
                   "Acertou!\n\n" +
                   "Dano causado: " + dano;
        }

        //ERRO
        return "Você lança Bola de Fogo!\n\n" +
               "Rolagem: " + rolagem + "\n" +
               "Errou!";
    }

    //GUERREIRO
    public String ataqueEspada() {
        int rolagem = d20();
        int dano = jogador.getForcaFinal() + 2;

        //ERRO CRÍTICO
        if (rolagem == 1) {
            jogador.receberDano(2);

            return "Você golpeia com a espada.\n\n" +
                   "Rolagem: 1\n\n" +
                   "Falha crítica!\n" +
                   "Você se machuca e recebe 2 de dano.";
        }

        //ACERTO CRÍTICO
        if (rolagem == 20) {
            int crit = dano * 2;
            inimigo.receberDano(crit);

            return "Você desfere um golpe perfeito!\n\n" +
                   "Rolagem: 20\n" +
                   "Crítico!\n\n" +
                   "Dano causado: " + crit;
        }

        //ACERTO
        if (rolagem >= inimigo.getDefesa()) {
            inimigo.receberDano(dano);

            return "Você ataca com a espada!\n\n" +
                   "Rolagem: " + rolagem + "\n" +
                   "Acertou!\n\n" +
                   "Dano causado: " + dano;
        }

        //ERRO
        return "Você ataca com a espada!\n\n" +
               "Rolagem: " + rolagem + "\n" +
               "Errou!";
    }

    public String defenderEscudo() {
        int rolagem = d20();
        int reducao = rolagem / 2;
        int rolagemInimigo = d20();
        int defesaJogador = jogador.getDestrezaFinal() / 2;

        String texto = "Você ergue o escudo.\n\n" +
                       "Rolagem de resistência: " + rolagem + "\n" +
                       "Redução de dano: " + reducao + "\n\n" +
                       inimigo.getNome() + " ataca logo em seguida!\n\n" +
                       "Rolagem do inimigo: " + rolagemInimigo + "\n" +
                       "Defesa necessária: " + defesaJogador + "\n\n";

        if (rolagemInimigo == 1) {
            inimigo.receberDano(2);
            return texto + inimigo.getNome() + " falha criticamente e recebe 2 de dano.";
        }

        if (rolagemInimigo >= defesaJogador) {
            int dano = inimigo.getAtaque() - reducao;

            if (dano < 0) {
                dano = 0;
            }

            jogador.receberDano(dano);

            texto += inimigo.getNome() + " acertou o ataque!\n\n" +
                     "Dano reduzido pelo escudo.\n" +
                     "Dano recebido: " + dano + "\n\n" +
                     "Sua vida: " + jogador.getVidaAtual() + "/" + jogador.calcularVida() +
                     textoMorteJogador();

            return texto;
        }

        return texto + inimigo.getNome() + " errou o ataque.";
    }

    //CAÇADOR
    public String ataqueCacador() {
        int rolagem = d20();
        int dano = jogador.getForcaFinal() + 6;

        //ERRO CRÍTICO
        if (rolagem == 1) {
            jogador.receberDano(2);

            return "Você tenta atacar.\n\n" +
                   "Rolagem: 1\n\n" +
                   "Falha crítica!\n" +
                   "Você se fere ao manusear a adaga e recebe 2 de dano.";
        }

        //ACERTO CRÍTICO
        if (rolagem == 20) {
            int crit = dano * 2;
            inimigo.receberDano(crit);
            inimigo.setSangrando(true);

            return "Você acerta um ponto vital!\n\n" +
                   "Rolagem: 20\n" +
                   "Crítico!\n\n" +
                   "Dano causado: " + crit + "\n\n" +
                   inimigo.getNome() + " está sangrando!";
        }

        //ACERTO
        if (rolagem >= inimigo.getDefesa()) {
            inimigo.receberDano(dano);

            return "Você ataca com precisão.\n\n" +
                   "Rolagem: " + rolagem + "\n" +
                   "Acertou!\n\n" +
                   "Dano causado: " + dano;
        }

        //ERRO
        return "Você ataca com precisão.\n\n" +
               "Rolagem: " + rolagem + "\n" +
               "Errou!";
    }

    public String esquivarCacador() {
        int rolagem = d20();
        int testeAcrobacia = jogador.getDestrezaFinal() / 2;

        String texto = "Você tenta se esquivar.\n\n" +
                       "Rolagem de acrobacia: " + rolagem + "\n" +
                       "Dificuldade necessária: " + testeAcrobacia + "\n\n";

        if (rolagem > testeAcrobacia) {
            return texto + "Você esquivou do ataque de " + inimigo.getNome() + "!";
        }

        texto += "Você falhou na esquiva.\n\n";
        texto += ataqueInimigo();

        return texto;
    }

    private String textoMorteJogador() {
        if (jogador.estaMorto()) {
            return "\n\nVocê foi derrotado...";
        }

        return "";
    }

    public boolean inimigoMorreu() { return inimigo.getVidaAtual() <= 0; }
    public NPC getInimigo() { return inimigo; }
    public Personagem getJogador() { return jogador; }
}
