package c04_repeticao.enquanto_while.teste_de_mesa;

/**
 * <p><b>Treina:</b> teste de mesa com while.
 */
public class Exercicio1 {
    public static void main(String[] args) {
        int x = 0;
        while (x < 5) {
            int y = x * 3;
            System.out.println(y);
            x = x + 1;
        }
        System.out.println("Fim");

    }
}
