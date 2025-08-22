package EX6;

public class Arma {
    String nome;
    int poder;
    int resistencia = 100;
    String descrição;

    public int mostrarinfoarma() {
        this.resistencia -= 2;
        System.out.println("Perdeu 2 de resistencia!!");

        return resistencia;

    }
}

