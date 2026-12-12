package batalhanaval;

/****************************
 Jogo.java
 Descrição: Classe responsável pelas regras e pelo controle da partida:
 de quem é a vez, contagem de jogadas, pontuação e fim de jogo.
 O jogo termina quando:
 - um jogador afunda todos os navios do adversário; ou
 - os dois jogadores atingem o número máximo de jogadas.
   Nesse caso vence quem acertou mais compartimentos (ou dá empate).
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Jogo {

    public enum Modo {
        CONTRA_BOT,
        DOIS_JOGADORES
    }

    private Jogador jogador1;
    private Jogador jogador2;
    private Bot bot;
    private Modo modo;
    private int maxJogadas;

    private int turno;
    private boolean terminou;
    private String mensagem;

    public Jogo(Modo modo, int maxJogadas) {
        this.modo = modo;
        this.maxJogadas = maxJogadas;

        jogador1 = new Jogador("Jogador 1");
        if (modo == Modo.CONTRA_BOT) {
            jogador2 = new Jogador("Bot");
            bot = new Bot();
        } else {
            jogador2 = new Jogador("Jogador 2");
        }

        Main.distribuirFrota(jogador1.getTabuleiro());
        Main.distribuirFrota(jogador2.getTabuleiro());

        turno = 1;
        terminou = false;
        mensagem = "Partida iniciada! Vez de " + jogador1.getNickname() + ".";
    }

    /*
     * Executa a jogada do jogador da vez na posição (linha, coluna) do tabuleiro adversário.
     * No modo contra o Bot, o Bot responde logo em seguida.
     */
    public void jogar(int linha, int coluna) {
        if (terminou) {
            return;
        }

        String resultado = realizarTiro(getJogadorAtual(), getAdversarioAtual(), linha, coluna);
        if (resultado == null) {
            mensagem = "Essa posição já foi jogada. Escolha outra.";
            return;  // não conta como jogada
        }
        mensagem = resultado;
        if (verificarFim()) {
            return;
        }

        if (modo == Modo.CONTRA_BOT) {
            int[] tiro = bot.escolherTiro(jogador1.getTabuleiro());
            mensagem += " " + realizarTiro(jogador2, jogador1, tiro[0], tiro[1]);
            if (verificarFim()) {
                return;
            }
            mensagem += " Sua vez.";
        } else {
            turno = (turno == 1) ? 2 : 1;
            mensagem += " Agora é a vez de " + getJogadorAtual().getNickname() + ".";
        }
    }

    /*
     * Faz um tiro do atacante no tabuleiro do defensor e conta a jogada.
     * Retorna o texto do resultado, ou null se a posição já foi jogada ou é inválida.
     */
    private String realizarTiro(Jogador atacante, Jogador defensor, int linha, int coluna) {
        String resultado = defensor.getTabuleiro().atirar(linha, coluna);
        if (resultado.equals(Tabuleiro.REPETIDO) || resultado.equals(Tabuleiro.INVALIDO)) {
            return null;
        }

        atacante.registrarJogada();
        String posicao = "" + (char) ('A' + linha) + (coluna + 1);

        if (resultado.equals(Tabuleiro.ACERTO)) {
            atacante.adicionarPonto();
            return atacante.getNickname() + " acertou um navio em " + posicao + "!";
        }
        return atacante.getNickname() + " atirou na água em " + posicao + ".";
    }

    /* Confere se a partida acabou e, se sim, define o vencedor na mensagem. */
    private boolean verificarFim() {
        if (jogador2.getTabuleiro().todosNaviosAfundados()) {
            terminou = true;
            mensagem = jogador1.getNickname() + " afundou todos os navios e venceu a partida!";
        } else if (jogador1.getTabuleiro().todosNaviosAfundados()) {
            terminou = true;
            mensagem = jogador2.getNickname() + " afundou todos os navios e venceu a partida!";
        } else if (jogador1.getJogadas() >= maxJogadas && jogador2.getJogadas() >= maxJogadas) {
            terminou = true;
            mensagem = "Fim das " + maxJogadas + " jogadas! " + getResultadoPorPontos();
        }
        return terminou;
    }

    private String getResultadoPorPontos() {
        int pontos1 = jogador1.getScore();
        int pontos2 = jogador2.getScore();
        if (pontos1 > pontos2) {
            return jogador1.getNickname() + " venceu por " + pontos1 + " x " + pontos2 + " acertos.";
        } else if (pontos2 > pontos1) {
            return jogador2.getNickname() + " venceu por " + pontos2 + " x " + pontos1 + " acertos.";
        }
        return "Empate: " + pontos1 + " x " + pontos2 + " acertos.";
    }

    public Jogador getJogadorAtual() {
        return turno == 1 ? jogador1 : jogador2;
    }

    public Jogador getAdversarioAtual() {
        return turno == 1 ? jogador2 : jogador1;
    }

    public Jogador getJogador1() {
        return jogador1;
    }

    public Jogador getJogador2() {
        return jogador2;
    }

    public Modo getModo() {
        return modo;
    }

    public int getMaxJogadas() {
        return maxJogadas;
    }

    public boolean terminou() {
        return terminou;
    }

    public String getMensagem() {
        return mensagem;
    }
}
