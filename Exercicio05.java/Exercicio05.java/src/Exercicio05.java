// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a nota 1: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite a nota 2: ");
        double n2 = sc.nextDouble();

        System.out.print("Digite a nota 3: ");
        double n3 = sc.nextDouble();

        double media = (n1 + n2 + n3) / 3;

        System.out.printf("Média: %.2f", media);

        sc.close();
    }
}