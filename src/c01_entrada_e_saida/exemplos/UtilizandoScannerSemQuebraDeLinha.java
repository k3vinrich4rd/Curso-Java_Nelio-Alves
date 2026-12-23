package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler String, int e double em sequência, sem nextLine().
 * <p>Por que: next(), nextInt() e nextDouble() ignoram espaços e Enters, então não há sobra para
 * limpar.
 * <p>Observe: os valores podem ser digitados na mesma linha ou um por linha.
 */
public class UtilizandoScannerSemQuebraDeLinha {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String x = input.next();
        int y = input.nextInt();
        double z = input.nextDouble();

        System.out.println("Dados digitados:");
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        input.close();
    }
}
