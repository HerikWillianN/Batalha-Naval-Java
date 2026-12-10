/****************************
 Bot.java
 Descrição: Classe que representa o adversário computador.
 @author: Luiz Eduardo
 ****************************/

import java.util.Random;

public class Bot {

    private Random random;

    public Bot() {
        random = new Random();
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
