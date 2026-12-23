package c04_repeticao.para_for.exemplos;

/**
 * for com duas variáveis de controle.
 * <p>Por que: a vírgula permite iniciar e atualizar várias variáveis no mesmo laço.
 * <p>Observe: i e j andam juntos de 0 a 9.
 */
public class MultiplasComparacoes {
    public static void main(String[] args) {
        // as duas precisam ser do mesmo tipo
        for (int i = 0, j = 0; i < 10 && j < 10; i++, j++) {
            System.out.println("Value i: " + i);
            System.out.println("Value j: " + j);
        }
    }
}
