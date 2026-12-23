package c07_poo.membros_estaticos.segunda_versao.util;

/**
 * Calculadora com métodos de instância.
 * <p>Por que: serve de comparação com Calculator2, toda static.
 * <p>Observe: PI é final, mas cada objeto tem o seu.
 */
public class Calculator {
    public final double PI = 3.14159; //Constante

    public double circumference(double radius){
        return 2.0 * PI * radius;
    }

    public double volume(double radius){
        return 4.0 * PI * Math.pow(radius, 3) / 3.0;
    }
}
