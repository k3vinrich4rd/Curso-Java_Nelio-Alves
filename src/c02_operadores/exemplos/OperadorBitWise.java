package c02_operadores.exemplos;

/**
 * Operadores bit a bit: &amp; (E), | (OU) e ^ (OU exclusivo).
 * <p>Por que: operam em cada bit do número; úteis para máscaras e permissões.
 * <p>Observe: 89 = 01011001 e 60 = 00111100; a saída é 24, 125 e 101.
 */
public class OperadorBitWise {
    public static void main(String[] args) {

        int n1 = 89;
        int n2 = 60;
        // 1 só onde os dois têm 1  -> 00011000 = 24
        System.out.println(n1 & n2);
        // 1 onde pelo menos um tem 1 -> 01111101 = 125
        System.out.println(n1 | n2);
        // 1 onde os bits são diferentes -> 01100101 = 101
        System.out.println(n1 ^ n2);
    }
}
