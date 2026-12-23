package c04_repeticao.para_for.teste_de_mesa;

/**
 * <p><b>Treina:</b> teste de mesa: acompanhe as três variáveis.
 */
public class Exercicio2 {
    public static void main(String[] args) {
        int x = 0;
        int y = 0;
        for (int i = 1; i < 5; i++) {
            y = i - 1;
            x = i * 10;
            System.out.println(i);
        }
    }
}
