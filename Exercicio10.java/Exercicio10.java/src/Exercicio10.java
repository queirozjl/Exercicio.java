// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Distância (km): ");
        double distancia = sc.nextDouble();

        System.out.print("Velocidade média (km/h): ");
        double velocidade = sc.nextDouble();

        double tempoHoras = distancia / velocidade;

        int horas = (int) tempoHoras;
        int minutos = (int) ((tempoHoras - horas) * 60);

        System.out.println("Tempo estimado: " + horas + " horas e " + minutos + " minutos");

        sc.close();
    }
}