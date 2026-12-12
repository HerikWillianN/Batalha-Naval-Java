package batalhanaval;

/****************************
 Navio.java
 Descrição: Classe abstrata com as características comuns a todos os navios.
 Não é instanciada diretamente: os navios do jogo são as subclasses
 PortaAviao, NavioTanque, Contratorpedeiro e Submarino.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.

 Atributos:
 - nome: nome do navio
 - tamanho: tamanho do navio em número de compartimentos
 - simbolo: caractere que representa o navio
 - partes: vetor de compartimentos que formam o navio (composição:
   os compartimentos são criados pelo próprio navio)
 - acertos: quantos compartimentos do navio já foram atingidos
 ****************************/
public abstract class Navio {

    private String nome;
    private int tamanho;
    private char simbolo;
    private Compartimento[] partes;
    private int acertos;

    public Navio(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.simbolo = ' ';
        this.acertos = 0;
        inicializaCompartimentos();
    }

    public Navio(int tamanho, char simbolo) {
        this.nome = "";
        this.tamanho = tamanho;
        this.simbolo = simbolo;
        this.acertos = 0;
        inicializaCompartimentos();
    }

    public Navio() {
        this.nome = "";
        this.tamanho = 0;
        this.simbolo = ' ';
        this.acertos = 0;
        inicializaCompartimentos();
    }

    /* Cria os compartimentos do navio, numerados de 0 até tamanho - 1. */
    private void inicializaCompartimentos() {
        this.partes = new Compartimento[tamanho];
        for (int i = 0; i < tamanho; i++) {
            partes[i] = new Compartimento(this, i);
        }
    }

    public String getNome() {
        return this.nome;
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public char getSimbolo() {
        return this.simbolo;
    }

    public Compartimento getParte(int id) {
        return partes[id];
    }

    public void registrarAcerto() {
        if (acertos < tamanho) {
            acertos++;
        }
    }

    public int getAcertos() {
        return this.acertos;
    }

    public boolean estaAfundado() {
        return acertos >= tamanho;
    }
}
