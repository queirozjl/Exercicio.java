// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Distância percorrida (km): ");
        double distancia = sc.nextDouble();

        System.out.print("Combustível gasto (litros): ");
        double combustivel = sc.nextDouble();

        double consumo = distancia / combustivel;

        System.out.println("Consumo médio: " + consumo + " km/l");

        sc.close();
    }
}