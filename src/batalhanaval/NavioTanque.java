package batalhanaval;

/****************************
 NavioTanque.java
 Descrição: Classe que representa um navio do tipo navio-tanque (4 compartimentos).
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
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
