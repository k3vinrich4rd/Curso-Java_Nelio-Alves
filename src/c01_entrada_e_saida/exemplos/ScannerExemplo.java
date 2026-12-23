package c01_entrada_e_saida.exemplos;

import java.util.Scanner;

/**
 * Ler texto do teclado com Scanner.
 * <p>Por que: nextLine() lê a linha inteira, com espaços ("Maria Clara" vem completo).
 * <p>Observe: cada pergunta espera um Enter e o texto volta exatamente como foi digitado.
 */
public class ScannerExemplo {
    public static void main(String[] args) {
        // Scanner ligado ao teclado (System.in); precisa de import java.util.Scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um nome: ");
        String primeiroNome = input.nextLine(); // lê a linha inteira, inclusive espaços
        System.out.print("Digite um segundo nome: "); // cuidado: next() antes de nextLine() deixa o resto da linha para trás
        String segundoNome = input.nextLine(); // mesma coisa: a linha toda
        // fecha o Scanner quando não há mais nada a ler
        input.close();

        System.out.println("O primeiro nome informado foi: " + primeiroNome);
        System.out.println("O segundo nome informado foi: " + segundoNome);

    }
}
