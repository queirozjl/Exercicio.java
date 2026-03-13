// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x;
        int y;

        System.out.print("Digite X: ");
        x = sc.nextInt();

        System.out.print("Digite Y: ");
        y = sc.nextInt();

        int resto = x % y;

        System.out.println("O resto da divisão de " + x + " por " + y + " é: " + resto);

        sc.close();
    }
}