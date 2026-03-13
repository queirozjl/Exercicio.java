// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário atual: ");
        double salario = sc.nextDouble();

        double novoSalario = salario * 1.07;

        System.out.println("Salário original: R$ " + salario);
        System.out.println("Novo salário: R$ " + novoSalario);

        sc.close();
    }
}