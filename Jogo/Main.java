/****************************
 Main.java
 Classe Principal do jogo Batalha Naval.
 @author: Luiz Eduardo
 ****************************/

import javax.swing.SwingUtilities;
import java.util.Random;

public class Main {

    public static final int TAMANHO_PORTA_AVIAO = 5;
    public static final int TAMANHO_NAVIO_TANQUE = 4;
    public static final int TAMANHO_CONTRATORPEDEIRO = 3;
    public static final int TAMANHO_SUBMARINO = 2;

    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;

    public static final int NLINHAS_TABULEIRO = 10;
    public static final int NCOLUNAS_TABULEIRO = 10;

    public static Jogador jogador1;
    public static Jogador jogador2;

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new InterfaceGrafica();
        });
    }

    public static void inicializaJogo() {

        jogador1 = new Jogador("Jogador 1");
        jogador2 = new Jogador("Jogador 2");

        distribuirFrota(jogador1.getTabuleiro());
        distribuirFrota(jogador2.getTabuleiro());
    }

    public static void distribuirFrota(Tabuleiro tabuleiro) {

        colocaNavioTabuleiro(
                new Contratorpedeiro(TAMANHO_CONTRATORPEDEIRO, 'C'),
                tabuleiro
        );

        colocaNavioTabuleiro(
                new PortaAviao(TAMANHO_PORTA_AVIAO, 'A'),
                tabuleiro
        );

        colocaNavioTabuleiro(
                new NavioTanque(TAMANHO_NAVIO_TANQUE, 'T'),
                tabuleiro
        );

        colocaNavioTabuleiro(
                new Submarino(TAMANHO_SUBMARINO, 'S'),
                tabuleiro
        );
    }

    public static void colocaNavioTabuleiro(
            Navio navio, Tabuleiro tabuleiro) {

        Random random = new Random();

        int tentativas = 0;
        int limite = 1000;

        int linha;
        int coluna;
        int orientacao;

        do {

            if (tentativas++ >= limite) {
                throw new IllegalStateException(
                        "Não foi possível posicionar o navio."
                );
            }

            int posicao = random.nextInt(
                    NLINHAS_TABULEIRO * NCOLUNAS_TABULEIRO
            );

            linha = posicao / NCOLUNAS_TABULEIRO;
            coluna = posicao % NCOLUNAS_TABULEIRO;

            orientacao = random.nextInt(2);

        } while (!posicaoOkNavio(
                linha,
                coluna,
                orientacao,
                navio.getTamanho(),
                tabuleiro.getMatriz()
        ));

        incluiNavioTabuleiro(
                linha,
                coluna,
                orientacao,
                navio,
                tabuleiro.getMatriz()
        );

        tabuleiro.adicionarNavio(navio.getTamanho());
    }

    public static void incluiNavioTabuleiro(
            int linha,
            int coluna,
            int orientacao,
            Navio navio,
            Compartimento[][] matriz) {

        if (orientacao == HORIZONTAL) {

            for (int j = coluna;
                 j < coluna + navio.getTamanho(); j++) {

                Compartimento compartimento =
                        new Compartimento(navio, j - coluna);

                matriz[linha][j] = compartimento;

                navio.setParte(j - coluna, compartimento);
            }

        } else {

            for (int i = linha;
                 i < linha + navio.getTamanho(); i++) {

                Compartimento compartimento =
                        new Compartimento(navio, i - linha);

                matriz[i][coluna] = compartimento;

                navio.setParte(i - linha, compartimento);
            }
        }
    }

    public static boolean posicaoOkNavio(
            int linha,
            int coluna,
            int orientacao,
            int tamanhoNavio,
            Compartimento[][] matriz) {

        if (orientacao == HORIZONTAL) {

            if (coluna + tamanhoNavio > matriz[0].length) {
                return false;
            }

            for (int j = coluna;
                 j < coluna + tamanhoNavio; j++) {

                if (matriz[linha][j] != null) {
                    return false;
                }
            }

        } else {

            if (linha + tamanhoNavio > matriz.length) {
                return false;
            }

            for (int i = linha;
                 i < linha + tamanhoNavio; i++) {

                if (matriz[i][coluna] != null) {
                    return false;
                }
            }
        }

        return true;
    }
}
