package ex5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        zumbi Z = new zumbi();

       Z.nome = "Ze";

       System.out.println("ex5.zumbi tem:" + Z.vida);
       System.out.println("Quanto de dano recebeu:");
       Scanner sc = new Scanner(System.in);

       double dano = sc.nextDouble();

       Z.HP( dano);

        System.out.println("ex5.zumbi tem agora:" + Z.vida);
    }
}