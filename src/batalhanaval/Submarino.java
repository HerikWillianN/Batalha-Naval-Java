package batalhanaval;

/****************************
 Submarino.java
 Descrição: Classe que representa um navio do tipo submarino (2 compartimentos).
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Submarino extends Navio {

    public Submarino(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public Submarino() {
        super();
    }

    public Submarino(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
