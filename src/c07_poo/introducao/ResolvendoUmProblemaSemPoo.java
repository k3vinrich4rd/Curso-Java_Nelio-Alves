package c07_poo.introducao;

import java.util.Scanner;

/**
 * Área de dois triângulos SEM orientação a objetos.
 * <p>Por que: mostra o problema que a classe resolve (seis variáveis soltas e a fórmula repetida).
 * <p>Observe: compare com introducao/triangulo.
 */
public class ResolvendoUmProblemaSemPoo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the measures of triangle X: ");
        double xA = input.nextDouble();
        double xB = input.nextDouble();
        double xC = input.nextDouble();
        System.out.println("Enter the measures of triangle Y: ");
        double yA = input.nextDouble();
        double yB = input.nextDouble();
        double yC = input.nextDouble();

        // fórmula de Heron: p é o semiperímetro
        double p = (xA + xB + xC) / 2.0;
        double areaTriangleX = Math.sqrt(p * (p - xA) * (p - xB) * (p - xC));

        p = (yA + yB + yC) / 2.0;
        double areaTriangleY = Math.sqrt(p * (p - yA) * (p - yB) * (p - yC));

        System.out.printf("Triangle X area: %.4f\n", areaTriangleX);
        System.out.printf("Triangle Y area: %.4f\n", areaTriangleY);

        if (areaTriangleX > areaTriangleY) {
            System.out.println("Larger area: X");
        } else {
            System.out.println("Larger area: Y");
        }

        input.close();
    }
}
