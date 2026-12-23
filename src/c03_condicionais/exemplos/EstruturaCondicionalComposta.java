package c03_condicionais.exemplos;

import java.util.Scanner;

/**
 * if / else: dois caminhos.
 * <p>Por que: garante que exatamente um dos blocos execute.
 * <p>Observe: 11 mostra "Bom dia"; 12 já mostra "Boa tarde".
 */
public class EstruturaCondicionalComposta {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hora = input.nextInt();

        if (hora < 12) {
            System.out.println("Bom dia");
        } else {
            System.out.println("Boa tarde");
        }
    }
}
