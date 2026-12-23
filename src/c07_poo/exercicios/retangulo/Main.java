package c07_poo.exercicios.retangulo;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> ler largura e altura e imprimir o objeto.
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Rectangle rectangle = new Rectangle();

        System.out.println("Enter rectangle width and height: ");
        rectangle.width = input.nextDouble();
        rectangle.height = input.nextDouble();

        System.out.println(rectangle);
        input.close();
    }
}
