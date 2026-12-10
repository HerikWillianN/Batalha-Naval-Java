/****************************
 Jogo.java
 Descrição: Classe responsável pelo controle da partida.
 @author: Luiz Eduardo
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

    private int turno;
    private boolean terminou;
    private String mensagem;

    public Jogo(Modo modo) {

        this.modo = modo;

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
        mensagem = "Partida iniciada!";
    }

    public String jogar(int linha, int coluna) {

        if (terminou) {
            return "A partida já terminou.";
        }

        Jogador atacante = getJogadorAtual();
        Jogador defensor = getAdversarioAtual();

        String resultado = defensor.getTabuleiro().atirar(
                linha, coluna
        );

        if (resultado.equals("REPETIDO")) {
            return "Você já atirou nessa posição!";
        }

        if (resultado.equals("INVALIDO")) {
            return "Posição inválida!";
        }

        if (resultado.equals("ACERTO")) {

            atacante.adicionarPonto();

            mensagem = atacante.getNickname()
                    + " acertou um navio!";

        } else {

            mensagem = atacante.getNickname()
                    + " acertou a água.";
        }

        if (defensor.getTabuleiro().verificouVitoria()) {

            terminou = true;

            mensagem = atacante.getNickname()
                    + " venceu a partida!";

            return mensagem;
        }

        if (modo == Modo.CONTRA_BOT) {

            int[] tiro = bot.escolherTiro(
                    jogador1.getTabuleiro()
            );

            String resultadoBot = jogador1.getTabuleiro().atirar(
                    tiro[0], tiro[1]
            );

            if (resultadoBot.equals("ACERTO")) {

                jogador2.adicionarPonto();

                mensagem += " O Bot acertou seu navio!";

            } else {

                mensagem += " O Bot acertou a água.";
            }

            if (jogador1.getTabuleiro().verificouVitoria()) {

                terminou = true;

                mensagem = "O Bot venceu a partida!";
            }

        } else {

            turno = (turno == 1) ? 2 : 1;
        }

        return mensagem;
    }

    public Jogador getJogadorAtual() {
        return turno == 1 ? jogador1 : jogador2;
    }

    public Jogador getAdversarioAtual() {
        return turno == 1 ? jogador2 : jogador1;
    }

    public Tabuleiro getTabuleiroAlvo() {
        return getAdversarioAtual().getTabuleiro();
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

    public boolean terminou() {
        return terminou;
    }

    public String getMensagem() {
        return mensagem;
    }

    public int getTurno() {
        return turno;
    }
}
