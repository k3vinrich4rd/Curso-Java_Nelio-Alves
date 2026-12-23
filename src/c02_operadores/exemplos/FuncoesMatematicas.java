package c02_operadores.exemplos;

/**
 * Funções matemáticas da classe Math.
 * <p>Por que: raiz, potência e valor absoluto já vêm prontos, sem import.
 * <p>Observe: todas devolvem double aqui, mesmo quando o resultado é redondo (19683.0).
 */
public class FuncoesMatematicas {
    public static void main(String[] args) {
        double x = 3;
        double y = 9;
        double z = 100.0;

        double a;
        // Para saber a raiz quadrada de um número:
        a = Math.sqrt(x);
        System.out.println(a);

        double b;
        // Para saber a potenciação de um número:
        b = Math.pow(x, y);
        System.out.println(b);

        double c;
        // Para saber o valor absoluto de um número:
        c = Math.abs(y);
        System.out.println(c);
    }
}
