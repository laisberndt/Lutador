package Relacionamento_UFC;

public class Main {
    public static void main(String[] args) {
        Lutador l[] = new Lutador[3]; //lista
        l[2] = new Lutador("Lais", "Brasil", 17, 1.65, 62,
                500, 0, 0);
        l[1] = new Lutador("Julia", "Africa", 17, 1.65, 53,
                1, 2, 3);
        l[0] = new Lutador("Jhulia", "Brasil", 17, 1.0, 100,
                2, 2, 1);
/*
        l[0].apresentar();
        l[1].apresentar();
        l[2].apresentar();

        Lutador l1 = new Lutador("Julia", "Africa", 17, 1.65, 100,
                1, 1, 1);
        Lutador l2 = new Lutador("Jhulia", "China", 17, 1.0, 100,
                1, 1, 1);
*/
        Luta ufc = new Luta();
        ufc.marcarLuta(l[1], l[2]);
        ufc.lutar();
        l[1].status();
        l[2].status();
    }
}


/*package Relacionamento_UFC;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=========================================================");
        System.out.println("CADASTRO DE NOVO LUTADOR");

        System.out.print("Nome: ");
        String nome = input.nextLine();

        System.out.print("Nacionalidade: ");
        String nacionalidade = input.nextLine();

        System.out.print("Idade: ");
        int idade = input.nextInt();

        System.out.print("Altura (m): ");
        double altura = input.nextDouble();

        System.out.print("Peso (kg): ");
        double peso = input.nextDouble();

        System.out.print("Quantas vitórias? ");
        int vitorias = input.nextInt();
        System.out.print("Quantas derrotas? ");
        int derrotas = input.nextInt();
        System.out.print("Quantos empates ? ");
        int empates = input.nextInt();

        Lutador l1 = new Lutador(nome, nacionalidade, idade, altura, peso,
                vitorias, derrotas, empates);

        l1.apresentar();
        l1.status();

        input.close();
        System.out.println("=========================================================");
    }
}*/