package c07_poo.membros_estaticos.terceira_versao.util;

/**
 * Classe utilitária: tudo static.
 * <p>Por que: funções que só dependem dos parâmetros.
 * <p>Observe: PI é uma constante (static final, em MAIÚSCULAS).
 */
public class Calculator2 {
    public static final double PI = 3.14159; //Constante

    public static double circumference(double radius) {
        return 2.0 * PI * radius;
    }

    public static double volume(double radius) {
        return 4.0 * PI * Math.pow(radius, 3) / 3.0;
    }
}
