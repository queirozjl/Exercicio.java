// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double c = sc.nextDouble();

        double f = (c * 9.0/5) + 32;
        double k = c + 273.15;

        System.out.println("Fahrenheit: " + f + " °F");
        System.out.println("Kelvin: " + k + " K");

        sc.close();
    }
}