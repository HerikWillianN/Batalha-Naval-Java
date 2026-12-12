package batalhanaval;

import java.util.Random;

/****************************
 Bot.java
 Descrição: Classe que representa o adversário computador.
 Ele escolhe uma posição aleatória que ainda não foi jogada.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Bot {

    private Random random;

    public Bot() {
        this.random = new Random();
    }

    public int[] escolherTiro(Tabuleiro tabuleiro) {
        int linha;
        int coluna;

        do {
            linha = random.nextInt(tabuleiro.getNLinhas());
            coluna = random.nextInt(tabuleiro.getNColunas());
        } while (tabuleiro.jaAtirou(linha, coluna));

        return new int[]{linha, coluna};
    }
}
