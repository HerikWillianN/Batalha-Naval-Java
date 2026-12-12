package batalhanaval;

/****************************
 Navio.java
 Descrição: Classe com as características dos navios usados no jogo.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.

 Atributos:
 - nome: nome do navio
 - tamanho: tamanho do navio em número de compartimentos
 - simbolo: caractere que representa o navio
 - partes: vetor de compartimentos que formam o navio
 - acertos: quantos compartimentos do navio já foram atingidos
 ****************************/
public class Navio {

    private String nome;
    private int tamanho;
    private char simbolo;
    private Compartimento[] partes;
    private int acertos;

    public Navio(String nome, int tamanho) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.simbolo = ' ';
        this.partes = new Compartimento[tamanho];
        this.acertos = 0;
    }

    public Navio(int tamanho, char simbolo) {
        this.nome = "";
        this.tamanho = tamanho;
        this.simbolo = simbolo;
        this.partes = new Compartimento[tamanho];
        this.acertos = 0;
    }

    public Navio() {
        this.nome = "";
        this.tamanho = 0;
        this.simbolo = ' ';
        this.partes = null;
        this.acertos = 0;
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

    public void setParte(int id, Compartimento compartimento) {
        if (partes != null && id >= 0 && id < tamanho) {
            partes[id] = compartimento;
        }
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
