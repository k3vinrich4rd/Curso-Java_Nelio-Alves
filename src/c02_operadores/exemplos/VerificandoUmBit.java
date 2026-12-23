package c02_operadores.exemplos;

import java.util.Scanner;

/**
 * Testar se um bit específico está ligado usando uma máscara.
 * <p>Por que: (número &amp; máscara) só sobra diferente de zero se o bit da máscara estiver ligado.
 * <p>Observe: 32 a 63 ligam o 6º bit; 31 não.
 */
public class VerificandoUmBit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 0b = literal binário; aqui só o 6º bit (valor 32)
        int mask = 0b00100000;
        int n = input.nextInt();

        // os parênteses são obrigatórios: != tem precedência maior que &
        if ((n & mask) != 0) {
            System.out.println("6th bit is true!");
        } else {
            System.out.println("6th bit is false!");
        }

        input.close();
    }
}
