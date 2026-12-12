package batalhanaval;

/****************************
 Jogador.java
 Descrição: Classe que representa um jogador do jogo, com seu tabuleiro,
 seus pontos (acertos no adversário) e quantas jogadas já fez.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Jogador {

    private String nickname;
    private int score;
    private int jogadas;
    private Tabuleiro tabuleiro;

    public Jogador(String nickname) {
        this.nickname = nickname;
        this.score = 0;
        this.jogadas = 0;
        this.tabuleiro = new Tabuleiro(Main.NLINHAS_PADRAO_TABULEIRO, Main.NCOLUNAS_PADRAO_TABULEIRO);
    }

    public String getNickname() {
        return this.nickname;
    }

    public int getScore() {
        return this.score;
    }

    public int getJogadas() {
        return this.jogadas;
    }

    public Tabuleiro getTabuleiro() {
        return this.tabuleiro;
    }

    public void adicionarPonto() {
        this.score++;
    }

    public void registrarJogada() {
        this.jogadas++;
    }
}
