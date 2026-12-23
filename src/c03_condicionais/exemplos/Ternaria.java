package c03_condicionais.exemplos;

import java.util.Scanner;

/**
 * Operador ternário: condição ? valorSeVerdadeiro : valorSeFalso.
 * <p>Por que: escolhe um VALOR em uma linha, sem if/else.
 * <p>Observe: preço 10 dá desconto 1.0 (10%); preço 30 dá 1.5 (5%).
 */
public class Ternaria {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double price = input.nextDouble();
        double discount = (price < 20.0) ? price * 0.1 : price * 0.05;

        System.out.println(discount);

        input.close();

    }
}
