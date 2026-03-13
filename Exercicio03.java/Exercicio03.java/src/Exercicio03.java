// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final double COTACAO = 4.95;

        System.out.print("Digite o valor em dólar: ");
        double dolar = sc.nextDouble();

        double reais = dolar * COTACAO;

        System.out.println("Valor convertido: R$ " + reais);

        sc.close();
    }
}