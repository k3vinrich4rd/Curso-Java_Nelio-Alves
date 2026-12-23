package c01_entrada_e_saida.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> depurar um cálculo passo a passo no IntelliJ (área de um terreno e preço).
 */
public class Debug {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double largura = sc.nextDouble();
        double comprimento = sc.nextDouble();
        double metroQuadrado = sc.nextDouble();

        double area = largura * comprimento;
        double preco = area * metroQuadrado;

        System.out.printf("AREA = %.2f\n", area);
        System.out.printf("PRECO = %.2f\n", preco);

        sc.close();
    }
}
