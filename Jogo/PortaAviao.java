
/****************************
 PortaAviao.java
 Descrição: Classe que representa um navio do tipo porta-aviões.
 @author: Luiz Eduardo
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
