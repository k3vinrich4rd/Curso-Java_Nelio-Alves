package c03_condicionais.exemplos;

import java.util.Scanner;

/**
 * if dentro de else: três caminhos.
 * <p>Por que: o segundo teste só acontece se o primeiro falhar.
 * <p>Observe: compare com EstruturaCondicionalEncadeada2, que faz o mesmo sem aninhar.
 */
public class EstruturaCondicionalEncadeada {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("What time is it?");
        int hours = input.nextInt();

        if (hours < 12) {
            System.out.println("Good Morning");
        } else {
            if (hours < 18) {
                System.out.println("Good Afternoon");
            } else {
                System.out.println("Good Evening");
            }
        }
    }
}
