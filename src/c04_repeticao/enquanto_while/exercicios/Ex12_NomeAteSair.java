package c04_repeticao.enquanto_while.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> sentinela em texto com equalsIgnoreCase (nunca compare String com ==).
 */
public class Ex12_NomeAteSair {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Inform your name or s to quit: ");
        String name = input.nextLine();
        int sum = 0;

        while (!name.equalsIgnoreCase("s")) {
            System.out.println("Welcome " + name);
            System.out.print("Inform your name or s to quit: ");
            name = input.nextLine();
            sum++;
        }
        System.out.println("End of execution!");
        System.out.println("You typed your name " + sum + " times");
    }
}
