// Nome: João Lucas
// Matrícula: 1261927537

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Preço do produto: ");
        double preco = sc.nextDouble();

        System.out.print("Valor pago: ");
        double pago = sc.nextDouble();

        double troco = pago - preco;

        System.out.println("Troco: R$ " + troco);

        sc.close();
    }
}