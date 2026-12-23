package c07_poo.introducao.triangulo;

/**
 * Primeira classe: agrupa dados (a, b, c) e comportamento (area).
 * <p>Por que: a fórmula fica num lugar só e vale para qualquer triângulo.
 * <p>Observe: area() não recebe parâmetros; usa os atributos do próprio objeto.
 */
public class Triangle {
    public double a;
    public double b;
    public double c;

    public double area() {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
