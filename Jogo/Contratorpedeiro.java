/****************************
 Contratorpedeiro.java
 Descrição: Classe que representa um navio do tipo Contratorpedeiro.
 @author: Luiz Eduardo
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
