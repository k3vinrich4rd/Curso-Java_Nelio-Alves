package c03_condicionais.exemplos;

import java.util.Scanner;

/**
 * Cadeia if / else if / else.
 * <p>Por que: mesma lógica do aninhado, mas legível.
 * <p>Observe: a ordem importa; a primeira condição verdadeira vence.
 */
public class EstruturaCondicionalEncadeada2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("What time is it? ");
        int hours = input.nextInt();

        if (hours < 12) {
            System.out.println("Good Morning");
        // só é testado se as condições de cima forem falsas; por isso não precisa repetir hours >= 12
        } else if (hours < 18) {
            System.out.println("Good Afternoon");
        } else {
            System.out.println("Good Evening");
        }
    }
}
