package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler um número inteiro com nextInt().
 * <p>Por que: já devolve int, sem precisar converter.
 * <p>Observe: digitar uma letra lança InputMismatchException.
 */
public class UtilizandoScannerInt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x = input.nextInt();
        System.out.println("Você digitou: " + x);
        input.close();
    }
}
