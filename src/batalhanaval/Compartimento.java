package batalhanaval;

/****************************
 Compartimento.java
 Descrição: Classe que representa uma das partes (compartimentos) de um navio.
 @author: Luiz Eduardo, Luis Henrique e Herik Willian
 Baseado no projeto inicial do professor Leonardo Silva.
 ****************************/
public class Compartimento {

    private Navio navio;
    private int id;

    public Compartimento(Navio nv, int id) {
        this.navio = nv;
        this.id = id;
    }

    public Navio getNavio() {
        return this.navio;
    }

    public int getId() {
        return this.id;
    }
}
