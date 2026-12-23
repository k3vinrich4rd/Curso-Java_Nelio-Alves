package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

public class UtilizandoScannerDouble {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double x = input.nextDouble();
        System.out.printf("Você digitou: " + x);
        input.close();
    }
}
