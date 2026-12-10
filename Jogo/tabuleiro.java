
/****************************
 Tabuleiro.java
 Descrição: Classe que representa o tabuleiro do jogo.
 @author: Luiz Eduardo
 ****************************/

import java.util.HashSet;
import java.util.Set;

public class Tabuleiro {

    private int nLinhas;
    private int nColunas;
    private Compartimento[][] matriz;

    private boolean[][] tirosRealizados;
    private boolean[][] tirosAcertados;

    private int totalNavios;
    private int acertos;

    public Tabuleiro(int nLinhas, int nColunas) {

        this.nLinhas = nLinhas;
        this.nColunas = nColunas;

        this.matriz = new Compartimento[nLinhas][nColunas];

        this.tirosRealizados = new boolean[nLinhas][nColunas];
        this.tirosAcertados = new boolean[nLinhas][nColunas];

        inicializa();
    }

    public void inicializa() {

        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {

                matriz[i][j] = null;
                tirosRealizados[i][j] = false;
                tirosAcertados[i][j] = false;
            }
        }

        totalNavios = 0;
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

    public void adicionarNavio(int tamanho) {
        totalNavios += tamanho;
    }

    public String atirar(int linha, int coluna) {

        if (linha < 0 || linha >= nLinhas ||
            coluna < 0 || coluna >= nColunas) {

            return "INVALIDO";
        }

        if (tirosRealizados[linha][coluna]) {
            return "REPETIDO";
        }

        tirosRealizados[linha][coluna] = true;

        if (matriz[linha][coluna] != null) {

            tirosAcertados[linha][coluna] = true;

            Navio navio = matriz[linha][coluna].getNavio();

            navio.registrarAcerto();

            acertos++;

            return "ACERTO";
        }

        return "AGUA";
    }

    public boolean jaAtirou(int linha, int coluna) {
        return tirosRealizados[linha][coluna];
    }

    public boolean foiAcerto(int linha, int coluna) {
        return tirosAcertados[linha][coluna];
    }

    public boolean verificouVitoria() {
        return totalNavios > 0 && acertos >= totalNavios;
    }

    public int getTotalNavios() {
        return totalNavios;
    }

    public int getAcertos() {
        return acertos;
    }

    public int getNaviosAfundados() {

        Set<Navio> navios = new HashSet<>();

        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {

                if (matriz[i][j] != null) {
                    navios.add(matriz[i][j].getNavio());
                }
            }
        }

        int afundados = 0;

        for (Navio navio : navios) {

            if (navio.estaAfundado()) {
                afundados++;
            }
        }

        return afundados;
    }
}
