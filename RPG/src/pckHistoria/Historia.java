package pckHistoria;

import pckPersonagem.Personagem;

public class Historia {

    // INTRODUÇÃO
    public static String introducao() {
        return """
                Há cinco anos...

                Ao sul do mundo conhecido, existia uma pequena aldeia chamada Campbell.
                Um lugar simples, cercado por natureza e memórias tranquilas.

                Era lá que você vivia.
                Entre amigos, família... e dias que pareciam nunca ter fim.

                Até que, em uma tarde comum, algo mudou.

                Enquanto caminhava pela aldeia, dois homens encapuzados chamaram sua atenção.
                Eles não pertenciam àquele lugar.
                Havia algo estranho em seus passos, em seus mantos... em seu silêncio.

                Movido pela curiosidade, você decidiu segui-los.
                O caminho levou até um cume afastado.

                De longe, você observou os dois homens recitando palavras em uma língua desconhecida.
                A cena era hipnotizante.

                Por um momento, você apenas assistiu.
                Sem entender que estava presenciando o início do maior pesadelo da sua vida.

                O ritual se intensificou.
                O ar ficou pesado.

                E então...

                Luz.

                Uma luz branca envolveu tudo.
                Você, a aldeia... todos que conhecia.

                No instante seguinte...

                Silêncio.

                Quando recuperou os sentidos, já não estava mais em Campbell.
                O céu era diferente.
                O chão era estranho.
                E o silêncio parecia pesar sobre seus ombros.

                Sua família...
                Seus amigos...

                Todos haviam desaparecido.

                Desde aquele dia, um único objetivo guiava seus passos:
                encontrar os responsáveis, descobrir o que aconteceu e trazer todos de volta.

                Cinco anos se passaram.

                Sua jornada o levou ao norte, ao reino de Tavares.
                Você procurava respostas, rumores, qualquer pista sobre os homens encapuzados.

                Mas o destino não foi gentil.

                Uma guerra consumia aquelas terras.
                Tavares contra Aragorn.

                Gritos ecoavam pelos campos.
                Espadas colidiam.
                Fogo e fumaça cobriam o horizonte.

                Para sobreviver, você fugiu.
                A única rota possível era a floresta.

                A floresta parecia viva.
                Quanto mais avançava, mais sentia que algo observava você.

                Foi então que os viu.

                Dois homens caminhando entre as árvores.
                Encapuzados.
                Vestiam-se exatamente como aqueles do passado.

                Sem hesitar, você os seguiu.

                Os homens entraram em uma caverna escondida entre raízes antigas.
                Você foi atrás.

                Mas no instante em que cruzou a entrada...

                Tudo escureceu.

                Um golpe veio das sombras.

                E então...

                Nada.
                """;
    }
    public static String despertar() {
        return """
                Quando abriu os olhos novamente...

                Você estava amarrado.

                Ao seu redor, diversas criaturas o cercavam.
                Seus corpos eram marcados pela própria natureza.

                Raízes.
                Folhas.
                Olhos brilhando com fúria.

                E no meio deles...

                Uma figura se aproxima.

                O líder.

                Ele para à sua frente e diz:

                "Quem... é você?"
                """;
    }
    // APÓS CRIAÇÃO DA FICHA
    public static String depoisCriarFicha(Personagem p) {
        return p.getNome() + " respira fundo...\n\n" +
               "\"Meu nome é " + p.getNome() + "...\"\n\n" +
               "As criaturas se entreolham.\n\n" +
               "O líder dá um passo à frente.\n" +
               "Seu corpo carrega marcas da floresta, e seus olhos brilham com fúria contida.\n\n" +
               "Ele estreita os olhos e aponta em sua direção.\n\n" +
               "Líder (???):\n" +
               "\"Onde está o Coração da Floresta?\"";
    }

    // PRIMEIRA ÁRVORE DE ESCOLHAS
    public static String escolhaNaoSei(Personagem p) {
        return p.getNome() + " encara o líder, ainda confuso.\n\n" +
               p.getNome() + ":\n" +
               "\"Não faço a menor ideia do que você está falando.\"\n\n" +
               "O líder cerra os punhos.\n" +
               "As criaturas ao redor avançam um passo.\n\n" +
               "Líder (???):\n" +
               "\"So o que você estava fazendo dentro da Toca do Coração?\"";
    }
    public static String escolhaFicarCalado(Personagem p) {
        return p.getNome() + " permanece em silêncio.\n\n" +
               "O vento corta a caverna.\n" +
               "As criaturas observam, inquietas.\n\n" +
               "O líder se aproxima lentamente.\n\n" +
               "Líder (???):\n" +
               "\"Vou perguntar mais uma vez...\"\n\n" +
               "\"Onde está o Coração?\"";
    }
    public static String escolhaProvocar(Personagem p) {
        return p.getNome() + " ergue o olhar, mesmo amarrado.\n\n" +
               p.getNome() + ":\n" +
               "\"Não te interessa, otário.\"\n\n" +
               "O silêncio toma conta da caverna.\n\n" +
               "Então o líder acerta um soco seco em seu estômago.\n\n" +
               "Líder (???):\n" +
               "\"Está interessado em falar agora?\"";
    }
    public static String respostaPerseguiaEncapuzados(Personagem p) {
        return p.getNome() + " respira com dificuldade e tenta explicar.\n\n" +
               p.getNome() + ":\n" +
               "\"Eu estava perseguindo dois homens encapuzados.\"\n\n" +
               "\"Eles entraram naquela caverna.\"\n" +
               "\"Quando fui atrás, algo me atingiu pelas costas... e eu perdi a consciência.\"\n\n" +
               "O líder permanece em silêncio por alguns segundos.\n\n" +
               "Líder (???):\n" +
               "\"Se o que diz é verdade, então prove com sua força.\"\n\n" +
               "\"Através de um duelo contra nosso melhor guerreiro.\"\n\n" +
               "Ele ergue a voz.\n\n" +
               "\"Venha, Nox.\"";
    }
    public static String respostaNaoConto(Personagem p) {
        return p.getNome() + " força um sorriso, mesmo cercado.\n\n" +
               p.getNome() + ":\n" +
               "\"Não tenho motivos para contar nada a você.\"\n\n" +
               "O líder inclina a cabeça, irritado.\n\n" +
               "Líder (???):\n" +
               "\"Vamos ver se você continua sendo durão por tanto tempo.\"\n\n" +
               "\"Venha aqui, Nox.\"\n" +
               "\"Desamarrem ele.\"";
    }
    public static String respostaPrimeiroQuemSao(Personagem p) {
        return p.getNome() + " encara o líder com firmeza.\n\n" +
               p.getNome() + ":\n" +
               "\"Primeiro me conte quem são vocês.\"\n\n" +
               "O líder observa você por alguns instantes.\n" +
               "A fúria em seu rosto diminui, mas não desaparece.\n\n" +
               "Líder Druida (Legolas):\n" +
               "\"Somos os druidas que guardam esta floresta.\"\n\n" +
               "\"Meu nome é Legolas.\"\n" +
               "\"Sou o líder desta tribo.\"\n\n" +
               "Ele se aproxima novamente.\n\n" +
               "Legolas:\n" +
               "\"Agora nos diga... onde está o Coração?\"";
    }
    public static String respostaDepoisLegolas(Personagem p) {
        return p.getNome() + " balança a cabeça.\n\n" +
               p.getNome() + ":\n" +
               "\"Eu não faço a menor ideia.\"\n\n" +
               "\"Eu estava perseguindo dois homens encapuzados.\"\n" +
               "\"Eles entraram naquela caverna.\"\n" +
               "\"Quando fui atrás, fui atingido pelas costas e apaguei.\"\n\n" +
               "Legolas observa seu rosto, tentando encontrar mentira em suas palavras.\n\n" +
               "Legolas:\n" +
               "\"Se o que diz é verdade, então prove com sua força.\"\n\n" +
               "\"Através de um duelo contra nosso melhor guerreiro.\"\n\n" +
               "\"Venha, Nox.\"";
    }
    public static String respostaTudoBem(Personagem p) {
        return p.getNome() + " cospe o ar preso nos pulmões e fala entre tosses.\n\n" +
               p.getNome() + ":\n" +
               "\"Tudo bem... tudo bem...\"\n\n" +
               "\"Eu estava perseguindo dois homens encapuzados.\"\n" +
               "\"Eles entraram naquela caverna.\"\n" +
               "\"Quando fui atrás, fui atingido pelas costas e perdi a consciência.\"\n\n" +
               "\"Eu não faço a menor ideia do que seja o Coração da Floresta...\"\n" +
               "\"Muito menos onde ele está.\"\n\n" +
               "O líder permanece calado.\n\n" +
               "Líder (???):\n" +
               "\"Se o que diz é verdade, então prove com sua força.\"\n\n" +
               "\"Através de um duelo contra nosso melhor guerreiro.\"\n\n" +
               "\"Venha, Nox.\"";
    }
    public static String respostaVaiSeArrepender(Personagem p) {
        return p.getNome() + " levanta o olhar lentamente.\n\n" +
               p.getNome() + ":\n" +
               "\"Você vai se arrepender disso.\"\n\n" +
               "Algumas criaturas rosnam.\n" +
               "O líder, porém, apenas sorri de canto.\n\n" +
               "Líder (???):\n" +
               "\"Então nos prove.\"\n\n" +
               "\"Se vencer nosso melhor guerreiro, daremos a você o que quiser.\"\n\n" +
               "Ele ergue uma das mãos.\n\n" +
               "\"Soltem-no.\"\n" +
               "\"E chamem Nox.\"";
    }

    // BATALHA NOX
    public static String primeiraBatalha() {
        return """
                As cordas são cortadas.

                Você sente o sangue voltar aos braços.
                A dor ainda pulsa pelo corpo, mas não há tempo para fraquejar.

                As criaturas abrem espaço, formando um círculo ao seu redor.

                Do meio delas, surge Nox.

                Alto.
                Silencioso.
                Com marcas naturais cobrindo parte do rosto e dos braços.

                Ele não diz nada.
                Apenas assume posição de combate.

                Legolas observa de longe.

                Legolas:
                "Mostre-nos se suas palavras têm valor."

                A batalha contra Nox está prestes a começar.
                """;
    }

    // PÓS-NOX / DRUIDAS
    public static String caminho1(Personagem p) {
        return """
                Líder (???):
                "Vejo que você conseguiu provar seu valor na batalha contra Nox."

                "Agora eu, Legolas, líder dos Druidas, estou disposto a dar ouvidos a você."

                "Porém, caso se oponha a falar, não poderemos soltá-lo tão cedo."
                """;
    }
    public static String caminho2(Personagem p) {
        return """
                Líder Druida (Legolas):
                "Vejo que você conseguiu provar seu valor na batalha contra Nox."

                "Agora estou disposto a dar ouvidos a você."
                """;
    }
    public static String caminho3(Personagem p) {
        return "Líder Druida (Legolas):\n" +
               "\"Peço desculpas por ter duvidado de você, " + p.getNome() + ".\"\n\n" +
               "\"Em troca de seu perdão, prometemos ajudar com tudo ao nosso alcance.\"\n\n" +
               "\"Meu nome é Legolas, e sou o líder da tribo dos Druidas.\"";
    }
    public static String seguindo1(Personagem p) {
        return "Líder Druida (Legolas):\n" +
               "\"Muito prazer em te conhecer, " + p.getNome() + ".\"\n\n" +
               "\"Como já havia dito, sou Legolas, líder dos Druidas.\"\n\n" +
               "\"Gostaríamos de ajudar você em sua busca, pois eles também levaram algo que nos pertence.\"\n\n" +
               "\"O Coração da Vida.\"\n\n" +
               "\"Ele é responsável por cuidar e proteger nossa floresta. Sem ele, a floresta irá perecer.\"\n\n" +
               "\"E com esta guerra atingindo nossas terras, esse processo de destruição só irá acelerar...\"";
    }
    public static String seguindo2() {
        return """
                Líder Druida (Legolas):
                "Não sabemos muito sobre eles."

                "São chamados de O Culto."

                "Pelo que ouvimos, são pessoas que colocam toda sua determinação em coisas ligadas ao caos e à desordem."

                "Acreditamos que talvez eles estejam por trás da guerra entre Tavares e Aragorn."
                """;
    }
    public static String seguindo3() {
        return """
                Líder Druida (Legolas):
                "Peço que reconsidere sua partida."

                "Estamos com o mesmo objetivo em mente, e acredito que, se colaborarmos, poderemos alcançá-lo com maior facilidade."

                "Todavia, se seu desejo for seguir sozinho, iremos deixá-lo ir."
                """;
    }
    public static String seguindo4() {
        return """
                Líder Druida (Legolas):
                "Tudo bem. A partir de agora, deixaremos nossas diferenças de lado."

                "Seguiremos juntos diante de nosso objetivo."

                "Já solicitei alguns equipamentos para você. Acredito que serão melhores do que os que possui agora."

                "Em seguida, traçaremos nosso plano para encontrar O Culto."
                """;
    }
    public static String seguindo5() {
        return """
                Líder Druida (Legolas):
                "É uma pena que continue pensando assim."

                "Peço que se retire de nossa floresta. Caso contrário, teremos de recorrer à força."

                "E posso garantir que, contra o exército druida e as forças da floresta, suas forças não serão suficientes."

                "Ainda assim, desejo boa sorte em sua busca pelo Culto e por aqueles que os ajudam."
                """;
    }
    public static String conclusaoAliado() {
        return """
                Líder Druida (Legolas):
                "Agora que está tudo resolvido, vou repassar o plano."

                "Acreditamos que O Culto esteja influenciando esta guerra."

                "Para conseguir mais informações, você deve seguir até o reino de Tavares e pedir para falar com o Rei."

                "Eu e o Rei temos uma amizade de longa data. Se disser que eu o enviei, poderá conseguir as informações que precisa."

                "Siga pelas terras baixas, evitando os conflitos da guerra."

                "Agora descanse e parta assim que se sentir bem. O equipamento que preparamos está logo ali."

                "Boa sorte em sua jornada. Que a Mãe Natureza esteja convosco."
                """;
    }
    public static String conclusaoSozinho() {
        return """
                Após ser expulso da floresta pelos Druidas, você segue em direção a Tavares.

                Seu objetivo continua o mesmo:
                encontrar aqueles que fazem parte do Culto mencionado por Legolas.
                """;
    }

    // TAVARES
    public static String tavares() {
        return """
                Você se aproxima das regiões de Tavares.

                No horizonte, avista os destroços deixados pela guerra.

                Vilarejos em chamas.
                Casas destruídas.
                Corpos mutilados espalhados pelo caminho.

                Com a cabeça erguida, o olhar centrado no objetivo e o estômago firme, você segue adiante.

                Ao chegar próximo ao portão de entrada de Tavares, onde deveriam haver guardas, não encontra ninguém.

                Intrigado, avança cada vez mais para dentro do reino.

                Ao se aproximar da praça principal, você vê uma criatura imensa.

                Um grande Orc, agachado diante de uma pilha de corpos de soldados sem vida.

                Você fica paralisado.

                Depois de alguns segundos, começa a andar lentamente para trás, tentando sair dali sem ser percebido.

                Mas o medo torna seus passos descuidados.

                Você tropeça em um corpo degolado no chão.

                O Orc ouve.

                Ele ergue sua enorme clava, parecida com um tronco de árvore, e avança em sua direção com um olhar faminto.
                """;
    }
    public static String tavaresFugir() {
        return """
                Você corre em direção ao portão.

                Ao ver isso, o Orc se enfurece.

                De onde ele vem, não existe maior desrespeito do que dar as costas para um oponente.

                A ira toma conta da criatura.

                Com passos longos e pesados, ele dispara em sua direção e alcança você sem dificuldade.

                Sem opção, você se prepara para lutar.

                Mas agora o Orc está ainda mais forte.
                """;
    }
    public static String tavaresLutar() {
        return """
                Você saca sua arma e encara o Orc.

                A criatura percebe sua postura.

                Por um instante, parece demonstrar respeito.

                Então ergue a clava e se prepara para o combate.
                """;
    }
    public static String tavaresEsconder() {
        return """
                Você salta pela janela de uma casa próxima e se esconde.

                O Orc avança furioso, destruindo as moradias ao redor do ponto onde o viu desaparecer.

                Madeira se parte.
                Pedras desabam.
                O chão treme.

                Depois de algum tempo, ele desiste e retorna para a pilha de corpos.

                Agora ele está próximo da casa onde você se esconde.

                E você vê uma oportunidade.
                """;
    }
    public static String ataqueSurpresaOrc() {
        return """
                Você aproveita a distração do Orc.

                Com toda sua força, prepara um ataque surpresa.

                A batalha começa com vantagem para você.
                """;
    }
    public static String entradaCastelo() {
        return """
                Você respira fundo e se move em silêncio.

                Passo a passo, deixa a casa sem chamar atenção.

                O Orc continua distraído junto à pilha de corpos.

                Você segue em direção à entrada do castelo.
                """;
    }

    // CONFRONTO FINAL: MYTHNL
    public static String salaDoTrono() {
        return """
                Você adentra as portas pesadas do castelo de Tavares.
                O silêncio nos corredores de pedra é ensurdecedor.
                Tochas com chamas arroxeadas exalam um forte cheiro de magia antiga e corrupção.

                Seguindo o rastro de energia escura, você chega à grande Sala do Altar.
                No centro da sala, flutuando sobre um pilar de pedra negra, está o Coração da Vida.
                O artefato brilha fracamente, cercado por correntes de pura energia sombria.

                Diante do altar está um homem vestindo um manto negro adornado com runas caóticas.
                Ele se vira lentamente. Seu olhar é frio, penetrante e carregado de malícia.

                É ele. O líder supremo do Culto.
                """;
    }

    public static String confrontoMythnl(Personagem p) {
        return "Mythnl:\n" +
               "\"Ora, ora... Veja o que o vento trouxe. " + p.getNome() + ".\"\n\n" +
               "\"Você sobreviveu a Nox e passou pelo Orc. Impressionante para alguém vindo de uma aldeiazinha tão insignificante.\"\n\n" +
               p.getNome() + ":\n" +
               "\"Você... Você sabe quem eu sou? O que fez com Campbell há cinco anos?!\"\n\n" +
               "Mythnl solta uma risada sombria que ecoa pelas paredes do castelo.\n\n" +
               "Mythnl:\n" +
               "\"Campbell foi apenas o sacrifício necessário. Seus amigos, sua família... Suas almas alimentaram o início deste ritual.\"\n" +
               "\"E agora, com o Coração da Vida em minhas mãos, o mundo inteiro mergulhará no caos definitivo.\"\n" +
               "\"Sua jornada de vingança termina aqui!\"\n\n" +
               "Ele saca um cajado imbuído de poder destrutivo e avança!";
    }

    public static String vitoriaFinal() {
        return """
                Mythnl cai de joelhos, o cajado se partindo em pedaços.
                A energia sombria que o envolvia se dissipa completamente no ar.

                Mythnl:
                "Não... Isso não pode ser possível... O plano perfeito... destruído por um reles sobrevivente..."

                Com um último suspiro de fúria, o líder do Culto desaba sem vida no chão.

                As correntes escuras ao redor do Coração da Vida se quebram. 
                O artefato voa até suas mãos, brilhando com uma luz dourada, quente e acolhedora.

                Ao tocá-lo, uma onda de purificação se espalha por Tavares e por toda a floresta.
                Ao longe, você ouve os ecos das almas de Campbell sendo finalmente libertadas da maldição.
                Você sente que sua família e amigos estão em paz agora, agradecendo pelo seu heroísmo.

                A floresta voltará a florescer. O reino encontrará a paz.
                Sua promessa foi cumprida. Sua longa jornada chegou ao fim.

                PARABÉNS! VOCÊ COMPLETOU HEART OF LIFE COM SUCESSO!
                """;
    }
}