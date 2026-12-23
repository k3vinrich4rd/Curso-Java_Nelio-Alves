package c01_entrada_e_saida.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> fórmulas de área e printf com 3 casas.
 * <p>Enunciado: Fazer um programa que leia três valores com ponto flutuante de dupla precisão: A, B e
 * C. Em seguida, calcule e mostre: a) a área do triângulo retângulo que tem A por base e C por altura.
 * b) a área do círculo de raio C. (pi = 3.14159) c) a área do trapézio que tem A e B por bases e C por
 * altura. d) a área do quadrado que tem lado B. e) a área do retângulo que tem lados A e B.
 */
public class Ex06_AreasGeometricas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double A = input.nextDouble();
        double B = input.nextDouble();
        double C = input.nextDouble();

        double pi = 3.14159;

        double rightTriangleArea = A * C / 2;
        double radiusCircleArea = pi * C * C;
        double trapezeArea = (A + B) * C / 2;
        double squareArea = B * B;
        double rectangleArea = A * B;

        System.out.printf("TRIANGLE: %.3f\n", rightTriangleArea);
        System.out.printf("CIRCLE: %.3f\n", radiusCircleArea);
        System.out.printf("TRAPEZE: %.3f\n", trapezeArea);
        System.out.printf("SQUARE: %.3f\n", squareArea);
        System.out.printf("RECTANGLE: %.3f", rectangleArea);

        input.close();

    }
}
