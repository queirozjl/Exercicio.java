// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base (em cm): ");
        double base = sc.nextDouble();

        System.out.print("Digite a altura (em cm): ");
        double altura = sc.nextDouble();

        double area = base * altura;

        System.out.println("Área do retângulo: " + area + " cm²");

        sc.close();
    }
}