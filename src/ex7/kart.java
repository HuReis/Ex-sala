package ex7;

public class kart {
    String nome;
    motor motor;
    piloto piloto;

    public kart() {
        motor = new motor();
    }

    void pular(){
        System.out.println("Pulou");
    }
    void  soltarTurbo(){
        System.out.println("Soltando Turbo");
    }
    void  fazerDrift(){
        System.out.println("Fazer drift");
    }

}
