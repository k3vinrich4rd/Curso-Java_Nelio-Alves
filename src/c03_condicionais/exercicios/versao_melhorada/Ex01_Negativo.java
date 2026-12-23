package c03_condicionais.exercicios.versao_melhorada;

import java.util.Scanner;

/**
 * <p><b>Treina:</b> try-with-resources e catch.
 */
public class Ex01_Negativo {
    public static void main(String[] args) {
        // Usando try-with-resources para garantir que o Scanner seja fechado automaticamente
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite um número inteiro: ");
            int numero = scanner.nextInt();

            if (numero < 0) {
                System.out.println("NEGATIVO");
            } else {
                System.out.println("NÃO É NEGATIVO");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida. Por favor, insira um número inteiro.");
        }
    }
}
