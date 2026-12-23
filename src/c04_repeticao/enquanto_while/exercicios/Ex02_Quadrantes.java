package c04_repeticao.enquanto_while.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> while com duas condições de parada.
 * <p>Enunciado: Escreva um programa para ler as coordenadas (X,Y) de uma quantidade indeterminada de
 * pontos no sistema cartesiano. Para cada ponto escrever o quadrante a que ele pertence. O algoritmo
 * será encerrado quando pelo menos uma de duas coordenadas for NULA (nesta situação sem escrever
 * mensagem alguma).
 */
public class Ex02_Quadrantes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int axleX = input.nextInt();
        int axleY = input.nextInt();

        while (axleX != 0 && axleY != 0) {
            if (axleX > 0 && axleY > 0) {
                System.out.println("First");
                axleX = input.nextInt();
                axleY = input.nextInt();
            } else if (axleX < 0 && axleY > 0) {
                System.out.println("Second");
                axleX = input.nextInt();
                axleY = input.nextInt();
            } else if (axleX < 0) { // && axleY
                System.out.println("Third");
                axleX = input.nextInt();
                axleY = input.nextInt();
            } else {
                System.out.println("Fourth");
                axleX = input.nextInt();
                axleY = input.nextInt();
            }

        }
        input.close();
    }
}
