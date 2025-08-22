package EX6;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Arma A = new Arma();
        Personagem P = new Personagem();
        P.nome = "Hercules";
        String escolha;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Hercules tem:" + P.pontos + " de HP");
        System.out.println("Hercules deve ir para a guerra? (sim ou nao): ");
        escolha = entrada.next();
        if (escolha.equals("sim")) {
            System.out.println("Voce escolheu ir para a guerra");


        }else if (escolha.equals("nao")) {
                System.out.println("Voce escolheu ir para a guerra");
            } else {
                System.out.println("Resposta invalida. ");
            }
        System.out.println("....");

        System.out.println("!!Hercules levou um golpe!!!");
        P.HP();

        System.out.println("!!!Hercules encontrou uma arma!!!" + "Devemos usa-la? (sim ou nao): ");

        String escolha2 = entrada.next();

            if (escolha2.equals("sim")) {
            System.out.println("Voce escolheu usar a arma!!");
                } else if (escolha2.equals("nao")) {
            System.out.println("Voce escolheu nao usar a arma!!");
                    } else {
                        System.out.println("Resposta invalida. ");
                        }
        A.mostrarinfoarma();





        entrada.close();
    }


}
