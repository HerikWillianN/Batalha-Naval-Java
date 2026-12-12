package batalhanaval.ui;

import batalhanaval.Jogador;
import batalhanaval.Jogo;
import batalhanaval.Main;
import batalhanaval.Tabuleiro;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/****************************
 InterfaceGrafica.java
 Descrição: Tela (frame) do jogo Batalha Naval feita com Java Swing.
 Mostra os tabuleiros dos dois jogadores. Cada célula fica escondida até
 ser atingida: "X" vermelho = acerto em navio, "•" = tiro na água.
 O jogador da vez clica no tabuleiro do adversário para atirar.
 Esta classe fica no pacote "ui" e só cuida da parte visual;
 as regras do jogo ficam no pacote "batalhanaval" (classe Jogo).

 Prefixos dos componentes: frm = JFrame, pnl = JPanel, lbl = JLabel, btn = JButton.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 ****************************/
public class InterfaceGrafica {

    private static final Color COR_FUNDO = new Color(20, 43, 65);
    private static final Color COR_ESCONDIDA = new Color(85, 160, 195);
    private static final Color COR_AGUA = new Color(55, 115, 165);
    private static final Color COR_ACERTO = new Color(190, 65, 65);
    private static final Color COR_BORDA = new Color(35, 85, 115);

    private Jogo jogo;
    private int maxJogadas;

    private JFrame frmJogo;
    private JLabel lblStatus;
    private JLabel lblPlacar;
    private JLabel lblTabuleiro1;
    private JLabel lblTabuleiro2;
    private JButton[][] btnCelulas1;  // tabuleiro do Jogador 1
    private JButton[][] btnCelulas2;  // tabuleiro do Jogador 2 (ou do Bot)

    public InterfaceGrafica(int maxJogadas) {
        this.maxJogadas = maxJogadas;

        Object[] opcoes = {"Jogar contra o Bot", "Dois jogadores"};
        int escolha = JOptionPane.showOptionDialog(
                null,
                "Escolha o modo de jogo:\n(máximo de " + maxJogadas + " jogadas por jogador)",
                "Batalha Naval",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]);

        if (escolha == JOptionPane.CLOSED_OPTION) {
            return;
        }

        Jogo.Modo modo = (escolha == 0) ? Jogo.Modo.CONTRA_BOT : Jogo.Modo.DOIS_JOGADORES;
        jogo = new Jogo(modo, maxJogadas);
        criarInterface();
    }

    private void criarInterface() {
        // Deixa o "X" e o "•" brancos mesmo com a célula desabilitada (já jogada)
        UIManager.put("Button.disabledText", Color.WHITE);

        frmJogo = new JFrame("Batalha Naval");
        frmJogo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frmJogo.setResizable(false);

        JPanel pnlPrincipal = new JPanel(new BorderLayout(10, 10));
        pnlPrincipal.setBackground(COR_FUNDO);
        pnlPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Parte de cima: título, mensagem da jogada e placar
        JLabel lblTitulo = criarLabel("BATALHA NAVAL", Font.BOLD, 25);
        lblStatus = criarLabel("", Font.PLAIN, 15);
        lblPlacar = criarLabel("", Font.BOLD, 14);

        JPanel pnlSuperior = new JPanel(new GridLayout(3, 1, 5, 5));
        pnlSuperior.setOpaque(false);
        pnlSuperior.add(lblTitulo);
        pnlSuperior.add(lblStatus);
        pnlSuperior.add(lblPlacar);
        pnlPrincipal.add(pnlSuperior, BorderLayout.NORTH);

        // Centro: os dois tabuleiros lado a lado
        btnCelulas1 = new JButton[Main.NLINHAS_PADRAO_TABULEIRO][Main.NCOLUNAS_PADRAO_TABULEIRO];
        btnCelulas2 = new JButton[Main.NLINHAS_PADRAO_TABULEIRO][Main.NCOLUNAS_PADRAO_TABULEIRO];
        lblTabuleiro1 = criarLabel("", Font.BOLD, 15);
        lblTabuleiro2 = criarLabel("", Font.BOLD, 15);

        JPanel pnlTabuleiros = new JPanel(new GridLayout(1, 2, 25, 0));
        pnlTabuleiros.setOpaque(false);
        pnlTabuleiros.add(criarPainelTabuleiro(lblTabuleiro1, btnCelulas1, jogo.getJogador1()));
        pnlTabuleiros.add(criarPainelTabuleiro(lblTabuleiro2, btnCelulas2, jogo.getJogador2()));
        pnlPrincipal.add(pnlTabuleiros, BorderLayout.CENTER);

        // Parte de baixo: botão de novo jogo
        JButton btnNovoJogo = new JButton("Novo jogo");
        btnNovoJogo.addActionListener(e -> {
            frmJogo.dispose();
            SwingUtilities.invokeLater(() -> new InterfaceGrafica(maxJogadas));
        });

        JPanel pnlInferior = new JPanel();
        pnlInferior.setOpaque(false);
        pnlInferior.add(btnNovoJogo);
        pnlPrincipal.add(pnlInferior, BorderLayout.SOUTH);

        frmJogo.add(pnlPrincipal);
        atualizarTela();
        frmJogo.pack();
        frmJogo.setLocationRelativeTo(null);
        frmJogo.setVisible(true);
    }

    /* Monta o painel de um tabuleiro: título, números das colunas, letras das linhas e as células. */
    private JPanel criarPainelTabuleiro(JLabel lblTabuleiro, JButton[][] btnCelulas, Jogador dono) {
        int nLinhas = Main.NLINHAS_PADRAO_TABULEIRO;
        int nColunas = Main.NCOLUNAS_PADRAO_TABULEIRO;

        JPanel pnlGrade = new JPanel(new GridLayout(nLinhas + 1, nColunas + 1, 3, 3));
        pnlGrade.setOpaque(false);

        pnlGrade.add(new JLabel(""));  // canto vazio
        for (int coluna = 0; coluna < nColunas; coluna++) {
            pnlGrade.add(criarLabel(String.valueOf(coluna + 1), Font.BOLD, 13));
        }

        for (int linha = 0; linha < nLinhas; linha++) {
            pnlGrade.add(criarLabel(String.valueOf((char) ('A' + linha)), Font.BOLD, 13));

            for (int coluna = 0; coluna < nColunas; coluna++) {
                JButton btnCelula = new JButton();
                btnCelula.setPreferredSize(new Dimension(36, 36));
                btnCelula.setFont(new Font("Arial", Font.BOLD, 15));
                btnCelula.setFocusPainted(false);
                btnCelula.setBorder(BorderFactory.createLineBorder(COR_BORDA));

                final int l = linha;
                final int c = coluna;
                btnCelula.addActionListener(e -> processarJogada(dono, l, c));

                btnCelulas[linha][coluna] = btnCelula;
                pnlGrade.add(btnCelula);
            }
        }

        JPanel pnlTabuleiro = new JPanel(new BorderLayout(0, 8));
        pnlTabuleiro.setOpaque(false);
        pnlTabuleiro.add(lblTabuleiro, BorderLayout.NORTH);
        pnlTabuleiro.add(pnlGrade, BorderLayout.CENTER);
        return pnlTabuleiro;
    }

    private JLabel criarLabel(String texto, int estilo, int tamanho) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", estilo, tamanho));
        return lbl;
    }

    /* Clique numa célula: só vale se for no tabuleiro do adversário de quem está jogando. */
    private void processarJogada(Jogador donoDoTabuleiro, int linha, int coluna) {
        if (jogo.terminou() || donoDoTabuleiro != jogo.getAdversarioAtual()) {
            return;
        }

        jogo.jogar(linha, coluna);
        atualizarTela();

        if (jogo.terminou()) {
            JOptionPane.showMessageDialog(frmJogo, jogo.getMensagem(), "Fim de jogo",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void atualizarTela() {
        Jogador jogador1 = jogo.getJogador1();
        Jogador jogador2 = jogo.getJogador2();
        boolean alvo1 = !jogo.terminou() && jogo.getAdversarioAtual() == jogador1;
        boolean alvo2 = !jogo.terminou() && jogo.getAdversarioAtual() == jogador2;

        atualizarTabuleiro(btnCelulas1, jogador1.getTabuleiro(), alvo1);
        atualizarTabuleiro(btnCelulas2, jogador2.getTabuleiro(), alvo2);

        lblTabuleiro1.setText("Tabuleiro do " + jogador1.getNickname() + (alvo1 ? "  (clique para atirar)" : ""));
        lblTabuleiro2.setText("Tabuleiro do " + jogador2.getNickname() + (alvo2 ? "  (clique para atirar)" : ""));

        lblStatus.setText(jogo.getMensagem());
        lblPlacar.setText(textoPlacar(jogador1) + "     |     " + textoPlacar(jogador2));
    }

    /*
     * Mostra só as posições já atingidas; as outras continuam escondidas.
     * Só fica clicável o tabuleiro que é o alvo da jogada atual.
     */
    private void atualizarTabuleiro(JButton[][] btnCelulas, Tabuleiro tabuleiro, boolean ehAlvo) {
        for (int linha = 0; linha < tabuleiro.getNLinhas(); linha++) {
            for (int coluna = 0; coluna < tabuleiro.getNColunas(); coluna++) {
                JButton btnCelula = btnCelulas[linha][coluna];

                if (tabuleiro.foiAcerto(linha, coluna)) {
                    btnCelula.setBackground(COR_ACERTO);
                    btnCelula.setText("X");
                    btnCelula.setEnabled(false);
                } else if (tabuleiro.jaAtirou(linha, coluna)) {
                    btnCelula.setBackground(COR_AGUA);
                    btnCelula.setText("•");
                    btnCelula.setEnabled(false);
                } else {
                    btnCelula.setBackground(COR_ESCONDIDA);
                    btnCelula.setText("");
                    btnCelula.setEnabled(ehAlvo);
                }
            }
        }
    }

    private String textoPlacar(Jogador jogador) {
        return jogador.getNickname() + " - acertos: " + jogador.getScore()
                + ", jogadas: " + jogador.getJogadas() + "/" + maxJogadas;
    }
}
