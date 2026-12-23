package c01_entrada_e_saida.exercicios.versao_melhorada;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * <p><b>Treina:</b> constante final, validação de valor positivo e try/catch.
 * <p>Enunciado: Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da
 * área deste círculo com quatro casas decimais conforme exemplos. Fórmula da área: area = ? . raio2
 * Considere o valor de ? = 3.14159
 */
public class Ex02_AreaDoCirculo {
    public static void main(String[] args) {
        final double PI_VALUE = 3.14159;

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter radius value: ");
            double radiusValue = input.nextDouble();

            if (radiusValue <= 0) {
                System.out.println("Radius value must be positive.");
            } else {
                double formulaArea = PI_VALUE * Math.pow(radiusValue, 2);
                System.out.printf("A = %.4f%n", formulaArea);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        }
    }
}
