package c01_entrada_e_saida.exemplos;

import java.util.Locale;

/**
 * Locale: ponto ou vírgula como separador decimal.
 * <p>Por que: o printf usa o idioma do sistema; com Locale.US sai sempre com ponto.
 * <p>Observe: println mostra o número inteiro; %.2f e %.4f arredondam.
 */
public class SeparadorUSA {
    public static void main(String[] args) {
        // chame antes de criar o Scanner e de imprimir
        Locale.setDefault(Locale.US);

        double x = 3546.6577;
        System.out.println(x);
        // %.2f = duas casas; %n = quebra de linha
        System.out.printf("%.2f%n", x); 
        System.out.printf("%.4f%n", x);

    }
}
