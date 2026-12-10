
/****************************
 NavioTanque.java
 Descrição: Classe que representa um navio do tipo navio-tanque.
 @author: Luiz Eduardo
 ****************************/

public class NavioTanque extends Navio {

    public NavioTanque(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public NavioTanque() {
        super();
    }

    public NavioTanque(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
