package batalhanaval;

/****************************
 Tabuleiro.java
 Descrição: Classe que representa o tabuleiro de um jogador.
 - matriz: guarda onde estão os compartimentos dos navios (null = água).
 - atingida: guarda quais posições já foram jogadas pelo adversário.
   É ela que permite à tela mostrar só o que já foi atingido e
   continuar escondendo o resto.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Tabuleiro {

    public static final String ACERTO = "ACERTO";
    public static final String AGUA = "AGUA";
    public static final String REPETIDO = "REPETIDO";
    public static final String INVALIDO = "INVALIDO";

    private int nLinhas;
    private int nColunas;
    private Compartimento[][] matriz;
    private boolean[][] atingida;

    private int totalCompartimentos;
    private int acertos;

    public Tabuleiro(int nLinhas, int nColunas) {
        this.nLinhas = nLinhas;
        this.nColunas = nColunas;
        this.matriz = new Compartimento[nLinhas][nColunas];
        this.atingida = new boolean[nLinhas][nColunas];
        inicializa();
    }

    public void inicializa() {
        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {
                matriz[i][j] = null;
                atingida[i][j] = false;
            }
        }
        totalCompartimentos = 0;
        acertos = 0;
    }

    public Compartimento[][] getMatriz() {
        return this.matriz;
    }

    public int getNLinhas() {
        return nLinhas;
    }

    public int getNColunas() {
        return nColunas;
    }

    /* Soma os compartimentos de um navio recém-colocado no tabuleiro. */
    public void adicionarNavio(int tamanho) {
        totalCompartimentos += tamanho;
    }

    /*
     * Registra um tiro na posição (linha, coluna).
     * Retorna ACERTO, AGUA, REPETIDO (posição já jogada) ou INVALIDO (fora do tabuleiro).
     */
    public String atirar(int linha, int coluna) {
        if (linha < 0 || linha >= nLinhas || coluna < 0 || coluna >= nColunas) {
            return INVALIDO;
        }
        if (atingida[linha][coluna]) {
            return REPETIDO;
        }

        atingida[linha][coluna] = true;

        if (matriz[linha][coluna] != null) {
            matriz[linha][coluna].getNavio().registrarAcerto();
            acertos++;
            return ACERTO;
        }
        return AGUA;
    }

    public boolean jaAtirou(int linha, int coluna) {
        return atingida[linha][coluna];
    }

    public boolean foiAcerto(int linha, int coluna) {
        return atingida[linha][coluna] && matriz[linha][coluna] != null;
    }

    /* Todos os compartimentos de todos os navios foram atingidos. */
    public boolean todosNaviosAfundados() {
        return totalCompartimentos > 0 && acertos >= totalCompartimentos;
    }
}
