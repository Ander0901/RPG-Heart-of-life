package pckControle;

import pckHistoria.Historia;
import pckLuta.Luta;
import pckNPC.Nox;
import pckNPC.NPC;
import pckNPC.Orc;
import pckNPC.Mythnl; // Import do novo NPC
import pckPersonagem.*;
import pckView.ViewTerminal;

public class Controle {

    private ViewTerminal view;
    private Personagem jogador;
    private int caminhoDruida;

    public Controle() {
        view = new ViewTerminal();
        caminhoDruida = 1;
    }

    public void iniciar() {
        view.mostrarTitulo("HEART OF LIFE");
        view.mostrarTexto(Historia.introducao());
        view.pausar();

        view.mostrarTexto(Historia.despertar());
        view.pausar();

        criarPersonagem();
        iniciarInterrogatorio();
    }

    private void criarPersonagem() {
        view.mostrarTitulo("CRIAÇÃO DE PERSONAGEM");

        String nome = view.lerTexto("Nome: ");
        String genero = view.lerTexto("Gênero: ");

        Raca raca = escolherRaca();
        Classe classe = escolherClasse();

        int forca;
        int destreza;
        int inteligencia;

        while (true) {
            view.mostrarLinha();
            view.mostrarTexto("Distribua exatamente 30 pontos entre Força, Destreza e Inteligência.");

            forca = view.lerInteiro("Força: ");
            destreza = view.lerInteiro("Destreza: ");
            inteligencia = view.lerInteiro("Inteligência: ");

            int total = forca + destreza + inteligencia;

            if (total == 30) {
                break;
            }

            view.mostrarTexto("\nTotal inválido: " + total + ". Você precisa distribuir exatamente 30 pontos.");
        }

        jogador = new Personagem(nome, genero, raca, classe, forca, destreza, inteligencia);

        mostrarStatusJogador();
        view.pausar();
    }

    private Raca escolherRaca() {
        while (true) {
            view.mostrarTitulo("ESCOLHA SUA RAÇA");
            view.mostrarOpcao(1, "Humano");
            view.mostrarOpcao(2, "Elfo");
            view.mostrarOpcao(3, "Anão");

            int opcao = view.lerOpcao();

            if (opcao == 1) return new Humano();
            if (opcao == 2) return new Elfo();
            if (opcao == 3) return new Anao();

            view.mostrarTexto("Opção inválida.");
        }
    }

    private Classe escolherClasse() {
        while (true) {
            view.mostrarTitulo("ESCOLHA SUA CLASSE");
            view.mostrarOpcao(1, "Guerreiro");
            view.mostrarOpcao(2, "Caçador");
            view.mostrarOpcao(3, "Mago");

            int opcao = view.lerOpcao();

            if (opcao == 1) return new Guerreiro();
            if (opcao == 2) return new Cacador();
            if (opcao == 3) return new Mago();

            view.mostrarTexto("Opção inválida.");
        }
    }

    private void iniciarInterrogatorio() {
        view.mostrarTexto(Historia.depoisCriarFicha(jogador));
        view.mostrarLinha();
        view.mostrarOpcao(1, "Não faço ideia do que você está falando");
        view.mostrarOpcao(2, "Ficar calado");
        view.mostrarOpcao(3, "Não te interessa, otário");

        int opcao = view.lerOpcao();

        if (opcao == 1) linhaA();
        else if (opcao == 2) linhaB();
        else if (opcao == 3) linhaC();
        else {
            view.mostrarTexto("Opção inválida.");
            iniciarInterrogatorio();
        }
    }

    private void linhaA() {
        view.mostrarTexto(Historia.escolhaNaoSei(jogador));
        view.mostrarLinha();
        view.mostrarOpcao(1, "Eu estava perseguindo dois encapuzados");
        view.mostrarOpcao(2, "Não tenho motivos para contar");

        int opcao = view.lerOpcao();

        if (opcao == 1) {
            caminhoDruida = 1;
            view.mostrarTexto(Historia.respostaPerseguiaEncapuzados(jogador));
            iniciarBatalhaNox();
        } else if (opcao == 2) {
            caminhoDruida = 3;
            view.mostrarTexto(Historia.respostaNaoConto(jogador));
            iniciarBatalhaNox();
        } else {
            view.mostrarTexto("Opção inválida.");
            linhaA();
        }
    }

    private void linhaB() {
        view.mostrarTexto(Historia.escolhaFicarCalado(jogador));
        view.mostrarLinha();
        view.mostrarOpcao(1, "Eu não sei. Estava perseguindo encapuzados");
        view.mostrarOpcao(2, "Primeiro me conte quem são vocês");

        int opcao = view.lerOpcao();

        if (opcao == 1) {
            caminhoDruida = 1;
            view.mostrarTexto(Historia.respostaPerseguiaEncapuzados(jogador));
            iniciarBatalhaNox();
        } else if (opcao == 2) {
            view.mostrarTexto(Historia.respostaPrimeiroQuemSao(jogador));
            view.pausar();
            caminhoDruida = 2;
            view.mostrarTexto(Historia.respostaDepoisLegolas(jogador));
            iniciarBatalhaNox();
        } else {
            view.mostrarTexto("Opção inválida.");
            linhaB();
        }
    }

    private void linhaC() {
        view.mostrarTexto(Historia.escolhaProvocar(jogador));
        view.mostrarLinha();
        view.mostrarOpcao(1, "Tudo bem... eu explico");
        view.mostrarOpcao(2, "Você vai se arrepender disso");

        int opcao = view.lerOpcao();

        if (opcao == 1) {
            caminhoDruida = 1;
            view.mostrarTexto(Historia.respostaTudoBem(jogador));
            iniciarBatalhaNox();
        } else if (opcao == 2) {
            caminhoDruida = 3;
            view.mostrarTexto(Historia.respostaVaiSeArrepender(jogador));
            iniciarBatalhaNox();
        } else {
            view.mostrarTexto("Opção inválida.");
            linhaC();
        }
    }

    private void iniciarBatalhaNox() {
        view.pausar();
        view.mostrarTexto(Historia.primeiraBatalha());
        view.pausar();

        boolean venceu = executarBatalha(new Nox(), "BATALHA CONTRA NOX");

        if (!venceu) return;

        view.mostrarTitulo("VITÓRIA");
        view.mostrarTexto("Você venceu o druida Nox.");
        jogador.ganharExperiencia(100);
        view.mostrarTexto(jogador.mensagemNivel());
        mostrarStatusJogador();
        view.pausar();

        continuarAposNox();
    }

    private boolean executarBatalha(NPC inimigo, String titulo) {
        Luta luta = new Luta(jogador, inimigo);

        view.mostrarTitulo(titulo);
        view.mostrarTexto(luta.rolarIniciativa());
        view.pausar();

        if (!luta.jogadorComeca() && !jogador.estaMorto()) {
            view.mostrarTexto(luta.ataqueInimigo());
            view.pausar();
        }

        while (!jogador.estaMorto() && !luta.inimigoMorreu()) {
            mostrarStatusJogador();
            mostrarStatusInimigo(luta);
            view.mostrarTitulo("SUA AÇÃO");
            mostrarOpcoesDeCombate();

            int opcao = view.lerOpcao();
            boolean turnoDoInimigoDepois = opcao == 1;
            String resultado = ejecutarAcaoLuta(luta, opcao);

            view.mostrarTexto(resultado);
            view.pausar();

            if (!jogador.estaMorto() && !luta.inimigoMorreu() && turnoDoInimigoDepois) {
                view.mostrarTexto(luta.ataqueInimigo());
                view.pausar();
            }
        }

        if (jogador.estaMorto()) {
            view.mostrarTitulo("FIM DE JOGO");
            view.mostrarTexto("Você foi derrotado...");
            return false;
        }

        return true;
    }

    private void mostrarOpcoesDeCombate() {
        String classe = jogador.getClasse().getNome();

        if (classe.equals("Mago")) {
            view.mostrarOpcao(1, "Bola de Fogo");
        } else if (classe.equals("Guerreiro")) {
            view.mostrarOpcao(1, "Atacar com Espada");
            view.mostrarOpcao(2, "Defender com Escudo");
        } else if (classe.equals("Caçador")) {
            view.mostrarOpcao(1, "Atacar");
            view.mostrarOpcao(2, "Esquivar");
        }
    }

    private String ejecutarAcaoLuta(Luta luta, int opcao) {
        String classe = jogador.getClasse().getNome();

        if (classe.equals("Mago")) {
            if (opcao == 1) return luta.bolaDeFogo();
        } else if (classe.equals("Guerreiro")) {
            if (opcao == 1) return luta.ataqueEspada();
            if (opcao == 2) return luta.defenderEscudo();
        } else if (classe.equals("Caçador")) {
            if (opcao == 1) return luta.ataqueCacador();
            if (opcao == 2) return luta.esquivarCacador();
        }

        return "Opção inválida. Você perdeu a ação.";
    }

    private void continuarAposNox() {
        if (caminhoDruida == 1) {
            view.mostrarTexto(Historia.caminho1(jogador));
            opcoesCaminho1();
        } else if (caminhoDruida == 2) {
            view.mostrarTexto(Historia.caminho2(jogador));
            opcoesCaminho2();
        } else {
            view.mostrarTexto(Historia.caminho3(jogador));
            opcoesCaminho3();
        }
    }

    private void opcoesCaminho1() {
        view.mostrarLinha();
        view.mostrarOpcao(1, "Contar sua história");
        view.mostrarOpcao(2, "Questionar quem são os encapuzados");

        int opcao = view.lerOpcao();

        if (opcao == 1) seguindo1();
        else if (opcao == 2) seguindo2();
        else {
            view.mostrarTexto("Opção inválida.");
            opcoesCaminho1();
        }
    }

    private void opcoesCaminho2() {
        view.mostrarLinha();
        view.mostrarOpcao(1, "Contar sua história");
        view.mostrarOpcao(2, "Questionar quem são os encapuzados");
        view.mostrarOpcao(3, "Pedir ajuda dos Druidas");

        int opcao = view.lerOpcao();

        if (opcao == 1) seguindo1();
        else if (opcao == 2) seguindo2();
        else if (opcao == 3) seguindo4();
        else {
            view.mostrarTexto("Opção inválida.");
            opcoesCaminho2();
        }
    }

    private void opcoesCaminho3() {
        view.mostrarLinha();
        view.mostrarOpcao(1, "Me conte quem são os suspeitos encapuzados");
        view.mostrarOpcao(2, "Quero que vocês se submetam a mim");
        view.mostrarOpcao(3, "Peço desculpas e gostaria da ajuda de vocês");

        int opcao = view.lerOpcao();

        if (opcao == 1) seguindo2();
        else if (opcao == 2) seguindo5();
        else if (opcao == 3) seguindo4();
        else {
            view.mostrarTexto("Opção inválida.");
            opcoesCaminho3();
        }
    }

    private void seguindo1() {
        view.mostrarTexto(Historia.seguindo1(jogador));
        view.mostrarLinha();
        view.mostrarOpcao(1, "Fale mais sobre essas pessoas encapuzadas");
        view.mostrarOpcao(2, "Como devemos seguir agora?");

        int opcao = view.lerOpcao();

        if (opcao == 1) seguindo2();
        else if (opcao == 2) seguindo4();
        else {
            view.mostrarTexto("Opção inválida.");
            seguindo1();
        }
    }

    private void seguindo2() {
        view.mostrarTexto(Historia.seguindo2());
        view.mostrarLinha();
        view.mostrarOpcao(1, "Já passou da hora de me retirar");
        view.mostrarOpcao(2, "Vamos colaborar para encontrá-los");

        int opcao = view.lerOpcao();

        if (opcao == 1) seguindo3();
        else if (opcao == 2) seguindo4();
        else {
            view.mostrarTexto("Opção inválida.");
            seguindo2();
        }
    }

    private void seguindo3() {
        view.mostrarTexto(Historia.seguindo3());
        view.mostrarLinha();
        view.mostrarOpcao(1, "Ir embora");
        view.mostrarOpcao(2, "Tudo bem, seguirei com vocês");

        int opcao = view.lerOpcao();

        if (opcao == 1) seguindo5();
        else if (opcao == 2) seguindo4();
        else {
            view.mostrarTexto("Opção inválida.");
            seguindo3();
        }
    }

    private void seguindo4() {
        view.mostrarTexto(Historia.seguindo4());
        view.mostrarLinha();
        view.mostrarOpcao(1, "Perfeito, vamos adiante");
        view.mostrarOpcao(2, "Mudei de ideia, quero partir sozinho");

        int opcao = view.lerOpcao();

        if (opcao == 1) conclusaoAliado();
        else if (opcao == 2) seguindo5();
        else {
            view.mostrarTexto("Opção inválida.");
            seguindo4();
        }
    }

    private void seguindo5() {
        view.mostrarTexto(Historia.seguindo5());
        view.mostrarLinha();
        view.mostrarOpcao(1, "Ir embora");

        int opcao = view.lerOpcao();

        if (opcao == 1) conclusaoSozinho();
        else {
            view.mostrarTexto("Opção inválida.");
            seguindo5();
        }
    }

    private void conclusaoAliado() {
        view.mostrarTexto(Historia.conclusaoAliado());
        view.pausar();
        entrarEmTavares();
    }

    private void conclusaoSozinho() {
        view.mostrarTexto(Historia.conclusaoSozinho());
        view.pausar();
        entrarEmTavares();
    }

    private void entrarEmTavares() {
        view.mostrarTexto(Historia.tavares());
        view.mostrarLinha();
        view.mostrarOpcao(1, "Fugir em direção ao portão");
        view.mostrarOpcao(2, "Sacar sua arma");
        view.mostrarOpcao(3, "Se esconder");

        int opcao = view.lerOpcao();

        if (opcao == 1) {
            view.mostrarTexto(Historia.tavaresFugir());
            view.pausar();
            iniciarBatalhaOrc();
        } else if (opcao == 2) {
            view.mostrarTexto(Historia.tavaresLutar());
            view.pausar();
            iniciarBatalhaOrc();
        } else if (opcao == 3) {
            tavaresEsconder();
        } else {
            view.mostrarTexto("Opção inválida.");
            entrarEmTavares();
        }
    }

    private void tavaresEsconder() {
        view.mostrarTexto(Historia.tavaresEsconder());
        view.mostrarLinha();
        view.mostrarOpcao(1, "Atacar o Orc de surpresa");
        view.mostrarOpcao(2, "Sair em silêncio para a entrada do castelo");

        int opcao = view.lerOpcao();

        if (opcao == 1) {
            view.mostrarTexto(Historia.ataqueSurpresaOrc());
            view.pausar();
            iniciarBatalhaOrc();
        } else if (opcao == 2) {
            view.mostrarTexto(Historia.entradaCastelo());
            view.pausar();
            avancarParaCastelo(); // Continua a história em vez de finalizar
        } else {
            view.mostrarTexto("Opção inválida.");
            tavaresEsconder();
        }
    }

    private void iniciarBatalhaOrc() {
        boolean venceu = executarBatalha(new Orc(), "BATALHA CONTRA ORC BRUTAL");

        if (!venceu) return;

        view.mostrarTitulo("VITÓRIA");
        view.mostrarTexto("Você venceu o Orc Brutal.");
        jogador.ganharExperiencia(150);
        view.mostrarTexto(jogador.mensagemNivel());
        mostrarStatusJogador();
        view.pausar();
        
        avancarParaCastelo(); // Avança para o chefe final
    }

    // CONFRONTO COM O NOVO NPC OBRIGATÓRIO (MYTHNL)
    private void avancarParaCastelo() {
        view.limparTela();
        view.mostrarTitulo("O CONFRONTO FINAL");
        view.mostrarTexto(Historia.salaDoTrono());
        view.pausar();

        view.mostrarTexto(Historia.confrontoMythnl(jogador));
        view.pausar();

        iniciarBatalhaMythnl();
    }

    private void iniciarBatalhaMythnl() {
        boolean venceu = executarBatalha(new Mythnl(), "BATALHA FINAL: MYTHNL");

        if (!venceu) return;

        view.mostrarTitulo("VITÓRIA SUPREMA");
        view.mostrarTexto(Historia.vitoriaFinal());
        view.pausar();
    }

    private void mostrarStatusJogador() {
        view.mostrarStatus(
                jogador.getNome(),
                jogador.getVidaAtual(),
                jogador.calcularVida(),
                jogador.getManaAtual(),
                jogador.calcularMana(),
                jogador.getNivel(),
                jogador.getExperiencia()
        );
    }

    private void mostrarStatusInimigo(Luta luta) {
        view.mostrarLinha();
        view.mostrarTexto("INIMIGO: " + luta.getInimigo().getNome());
        view.mostrarTexto("Vida: " + luta.getInimigo().getVidaAtual() + "/" + luta.getInimigo().getVidaMaxima());
        view.mostrarLinha();
    }
}