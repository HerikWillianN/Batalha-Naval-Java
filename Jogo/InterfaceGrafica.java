/****************************
 InterfaceGrafica.java
 Descrição: Interface gráfica do jogo Batalha Naval.
 @author: Luiz Eduardo
 ****************************/

import javax.swing.*;
import java.awt.*;

public class InterfaceGrafica {

    private Jogo jogo;

    private JLabel statusLabel;
    private JLabel placarLabel;

    private JButton[][] botoes;

    private JFrame janela;

    public InterfaceGrafica() {

        Object[] opcoes = {
                "Jogar contra Bot",
                "Dois jogadores"
        };

        int escolha = JOptionPane.showOptionDialog(
                null,
                "Escolha o modo de jogo:",
                "Batalha Naval",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opcoes,
                opcoes[0]
        );

        if (escolha == -1) {
            return;
        }

        Jogo.Modo modo = escolha == 0
                ? Jogo.Modo.CONTRA_BOT
                : Jogo.Modo.DOIS_JOGADORES;

        jogo = new Jogo(modo);

        criarInterface();
    }

    private void criarInterface() {

        janela = new JFrame("Batalha Naval");

        janela.setSize(700, 650);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setResizable(false);

        JPanel painelPrincipal = new JPanel(
                new BorderLayout(10, 10)
        );

        painelPrincipal.setBackground(
                new Color(20, 43, 65)
        );

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel titulo = new JLabel(
                "BATALHA NAVAL",
                SwingConstants.CENTER
        );

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font("Arial", Font.BOLD, 25)
        );

        statusLabel = new JLabel(
                "Sua vez de jogar!",
                SwingConstants.CENTER
        );

        statusLabel.setForeground(Color.WHITE);

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 15)
        );

        placarLabel = new JLabel(
                "",
                SwingConstants.CENTER
        );

        placarLabel.setForeground(Color.WHITE);

        placarLabel.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        JPanel painelSuperior = new JPanel(
                new GridLayout(3, 1, 5, 5)
        );

        painelSuperior.setOpaque(false);

        painelSuperior.add(titulo);
        painelSuperior.add(statusLabel);
        painelSuperior.add(placarLabel);

        painelPrincipal.add(
                painelSuperior,
                BorderLayout.NORTH
        );

        JPanel painelTabuleiro = new JPanel(
                new GridLayout(10, 10, 3, 3)
        );

        painelTabuleiro.setBackground(
                new Color(20, 43, 65)
        );

        botoes = new JButton[10][10];

        for (int linha = 0; linha < 10; linha++) {

            for (int coluna = 0; coluna < 10; coluna++) {

                JButton botao = new JButton();

                botao.setBackground(
                        new Color(85, 160, 195)
                );

                botao.setForeground(Color.WHITE);

                botao.setFont(
                        new Font("Arial", Font.BOLD, 15)
                );

                botao.setFocusPainted(false);

                botao.setBorder(
                        BorderFactory.createLineBorder(
                                new Color(35, 85, 115)
                        )
                );

                final int l = linha;
                final int c = coluna;

                botao.addActionListener(
                        e -> processarJogada(l, c)
                );

                botoes[linha][coluna] = botao;

                painelTabuleiro.add(botao);
            }
        }

        painelPrincipal.add(
                painelTabuleiro,
                BorderLayout.CENTER
        );

        JButton novoJogo = new JButton("Novo jogo");

        novoJogo.addActionListener(e -> {

            janela.dispose();

            SwingUtilities.invokeLater(
                    InterfaceGrafica::new
            );
        });

        JPanel painelInferior = new JPanel();

        painelInferior.setOpaque(false);

        painelInferior.add(novoJogo);

        painelPrincipal.add(
                painelInferior,
                BorderLayout.SOUTH
        );

        janela.add(painelPrincipal);

        atualizarPlacar();
        atualizarTabuleiro();

        janela.setVisible(true);
    }

    private void processarJogada(int linha, int coluna) {

        jogo.jogar(linha, coluna);

        statusLabel.setText(jogo.getMensagem());

        atualizarTabuleiro();
        atualizarPlacar();

        if (jogo.terminou()) {

            JOptionPane.showMessageDialog(
                    janela,
                    jogo.getMensagem(),
                    "Fim de jogo",
                    JOptionPane.INFORMATION_MESSAGE
            );

            desabilitarTodosBotoes();
        }
    }

    private void atualizarTabuleiro() {

        Tabuleiro tabuleiro = jogo.getTabuleiroAlvo();

        for (int linha = 0; linha < 10; linha++) {

            for (int coluna = 0; coluna < 10; coluna++) {

                JButton botao = botoes[linha][coluna];

                if (tabuleiro.jaAtirou(linha, coluna)) {

                    botao.setEnabled(false);

                    if (tabuleiro.foiAcerto(linha, coluna)) {

                        botao.setBackground(
                                new Color(190, 65, 65)
                        );

                        botao.setText("X");

                    } else {

                        botao.setBackground(
                                new Color(55, 115, 165)
                        );

                        botao.setText("•");
                    }

                } else {

                    botao.setEnabled(!jogo.terminou());

                    botao.setBackground(
                            new Color(85, 160, 195)
                    );

                    botao.setText("");
                }
            }
        }

        if (jogo.getModo() == Jogo.Modo.DOIS_JOGADORES) {

            statusLabel.setText(
                    "Vez de: " +
                    jogo.getJogadorAtual().getNickname()
            );
        }
    }

    private void atualizarPlacar() {

        placarLabel.setText(
                jogo.getJogador1().getNickname()
                + ": " + jogo.getJogador1().getScore()
                + " pontos     |     "
                + jogo.getJogador2().getNickname()
                + ": " + jogo.getJogador2().getScore()
                + " pontos"
        );
    }

    private void desabilitarTodosBotoes() {

        for (JButton[] linha : botoes) {

            for (JButton botao : linha) {
                botao.setEnabled(false);
            }
        }
    }
}
