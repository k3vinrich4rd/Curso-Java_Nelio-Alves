package c04_repeticao.para_for.teste_de_mesa;

/**
 * <p><b>Treina:</b> teste de mesa: preveja a saída antes de rodar.
 */
public class Teste1 {
    public static void main(String[] args) {
        int x = 3;
        int y = 0;

        for (int i = 0; i < x; i++) {
            y += 5;
            System.out.println(i + "," + y);
        }
    }
}
