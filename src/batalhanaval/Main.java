package batalhanaval;

import batalhanaval.ui.InterfaceGrafica;

import java.util.Random;
import javax.swing.SwingUtilities;

/****************************
 Main.java
 Descrição: Classe principal do jogo Batalha Naval.
 Lê o número máximo de jogadas (args), abre a tela do jogo e
 distribui os navios aleatoriamente nos tabuleiros.

 Uso: java -cp bin batalhanaval.Main [numeroMaximoDeJogadas]
 Se o número não for informado (ou for inválido), o padrão é 10.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Main {

    public static final int TAMANHO_PORTA_AVIAO = 5;
    public static final int TAMANHO_NAVIO_TANQUE = 4;
    public static final int TAMANHO_CONTRATORPEDEIRO = 3;
    public static final int TAMANHO_SUBMARINO = 2;

    public static final int HORIZONTAL = 0;
    public static final int VERTICAL = 1;

    public static final int NLINHAS_TABULEIRO = 10;
    public static final int NCOLUNAS_TABULEIRO = 10;

    public static final int MAX_JOGADAS_PADRAO = 10;

    public static void main(String[] args) {
        int maxJogadas = lerMaxJogadas(args);
        SwingUtilities.invokeLater(() -> new InterfaceGrafica(maxJogadas));
    }

    /* Lê o número máximo de jogadas do primeiro argumento. Sem argumento ou inválido: 10. */
    public static int lerMaxJogadas(String[] args) {
        if (args.length == 0) {
            return MAX_JOGADAS_PADRAO;
        }
        try {
            int valor = Integer.parseInt(args[0]);
            if (valor > 0) {
                return valor;
            }
            System.err.println("O número de jogadas deve ser maior que zero. Usando " + MAX_JOGADAS_PADRAO + ".");
        } catch (NumberFormatException nfe) {
            System.err.println("Número de jogadas inválido: '" + args[0] + "'. Usando " + MAX_JOGADAS_PADRAO + ".");
        }
        return MAX_JOGADAS_PADRAO;
    }

    /* Coloca os quatro navios da frota em posições aleatórias do tabuleiro. */
    public static void distribuirFrota(Tabuleiro tabuleiro) {
        colocaNavioTabuleiro(new PortaAviao(TAMANHO_PORTA_AVIAO, 'A'), tabuleiro);
        colocaNavioTabuleiro(new NavioTanque(TAMANHO_NAVIO_TANQUE, 'T'), tabuleiro);
        colocaNavioTabuleiro(new Contratorpedeiro(TAMANHO_CONTRATORPEDEIRO, 'C'), tabuleiro);
        colocaNavioTabuleiro(new Submarino(TAMANHO_SUBMARINO, 'S'), tabuleiro);
    }

    /*
     * Sorteia uma posição (0 a 99) e uma orientação (horizontal ou vertical) até achar
     * um lugar válido para o navio. Se passar de 1000 tentativas, gera uma exceção
     * (evita ficar preso para sempre sorteando posições inválidas).
     */
    public static void colocaNavioTabuleiro(Navio navio, Tabuleiro tabuleiro) {
        Random random = new Random();
        int tentativas = 0;
        int limite = 1000;
        int linha;
        int coluna;
        int orientacao;

        do {
            if (tentativas++ >= limite) {
                throw new IllegalStateException("Não foi possível posicionar o navio.");
            }
            int posicao = random.nextInt(NLINHAS_TABULEIRO * NCOLUNAS_TABULEIRO);
            linha = posicao / NCOLUNAS_TABULEIRO;
            coluna = posicao % NCOLUNAS_TABULEIRO;
            orientacao = random.nextInt(2);
        } while (!posicaoOkNavio(linha, coluna, orientacao, navio.getTamanho(), tabuleiro.getMatriz()));

        incluiNavioTabuleiro(linha, coluna, orientacao, navio, tabuleiro.getMatriz());
        tabuleiro.adicionarNavio(navio.getTamanho());
    }

    /* Grava os compartimentos do navio na matriz, a partir de (linha, coluna). */
    public static void incluiNavioTabuleiro(int linha, int coluna, int orientacao,
                                            Navio navio, Compartimento[][] matriz) {
        if (orientacao == HORIZONTAL) {
            for (int j = coluna; j < coluna + navio.getTamanho(); j++) {
                Compartimento compartimento = new Compartimento(navio, j - coluna);
                matriz[linha][j] = compartimento;
                navio.setParte(j - coluna, compartimento);
            }
        } else {
            for (int i = linha; i < linha + navio.getTamanho(); i++) {
                Compartimento compartimento = new Compartimento(navio, i - linha);
                matriz[i][coluna] = compartimento;
                navio.setParte(i - linha, compartimento);
            }
        }
    }

    /* Verifica se o navio cabe no tabuleiro a partir de (linha, coluna) sem sobrepor outro navio. */
    public static boolean posicaoOkNavio(int linha, int coluna, int orientacao,
                                         int tamanhoNavio, Compartimento[][] matriz) {
        if (orientacao == HORIZONTAL) {
            if (coluna + tamanhoNavio > NCOLUNAS_TABULEIRO) {
                return false;  // passa da borda direita
            }
            for (int j = coluna; j < coluna + tamanhoNavio; j++) {
                if (matriz[linha][j] != null) {
                    return false;  // já tem navio nessa posição
                }
            }
        } else {
            if (linha + tamanhoNavio > NLINHAS_TABULEIRO) {
                return false;  // passa da borda de baixo
            }
            for (int i = linha; i < linha + tamanhoNavio; i++) {
                if (matriz[i][coluna] != null) {
                    return false;  // já tem navio nessa posição
                }
            }
        }
        return true;
    }
}
