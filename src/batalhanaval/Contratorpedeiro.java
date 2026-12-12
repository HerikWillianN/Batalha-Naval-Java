package batalhanaval;

/****************************
 Contratorpedeiro.java
 Descrição: Classe que representa um navio do tipo contratorpedeiro (3 compartimentos).
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Contratorpedeiro extends Navio {

    public Contratorpedeiro(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public Contratorpedeiro() {
        super();
    }

    public Contratorpedeiro(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
