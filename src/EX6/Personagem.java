package EX6;

public class Personagem {
    String nome;
    int pontos = 100;
    public int HP() {

        this.pontos -= 5;
        System.out.println("HP:" + this.pontos);

        return pontos;
    }
}
