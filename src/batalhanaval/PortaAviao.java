package batalhanaval;

/****************************
 PortaAviao.java
 Descrição: Classe que representa um navio do tipo porta-aviões (5 compartimentos).
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class PortaAviao extends Navio {

    public PortaAviao(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public PortaAviao() {
        super();
    }

    public PortaAviao(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}
