package c01_entrada_e_saida.exercicios;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> ler String, int e double em uma linha.
 */
public class LendoDadosNaMesmaLinha {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String x;
        int y;
        double z;

        x = input.next();
        y = input.nextInt();
        z = input.nextDouble();

        System.out.println("Dados digitados: ");
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);

        input.close();

    }
}
