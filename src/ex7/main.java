package ex7;

public class main {
    public static void main(String[] args) {
        piloto p1 = new piloto();
        piloto p2 = new piloto();
        kart k1 = new kart();
        kart k2 = new kart();

        k1.piloto = p1;
        k2.piloto = p2;

        p1.nome = "Mario";
        p2.nome = "luigi";
        p1.vilao = false;
        p2.vilao = true;

        k1.nome = "Detona";
        k2.nome = "Half";
        k1.motor.velocidadeMaxima = 100;
        k2.motor.velocidadeMaxima = 140;
        k1.motor.cilindradas = "50";
        k2.motor.cilindradas = "150";

        k1.motor.mostrarInfoMotor();
        k1.pular();
        k1.fazerDrift();
        k1.soltarTurbo();
        p1.soltaSuperPoder();
    }

}
