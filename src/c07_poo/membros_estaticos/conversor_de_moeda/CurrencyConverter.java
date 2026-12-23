package c07_poo.membros_estaticos.conversor_de_moeda;

/**
 * Conversor de dólar para real com atributos e método static (com 6% de imposto).
 * <p>Por que: exercício de membros estáticos.
 * <p>Observe: atributos static são compartilhados por todo o programa (não use assim para dados que
 * variam por objeto).
 */
public class CurrencyConverter {
    public static double priceDollar; //preçoDollar
    public static double amountOfDollarsPurchased; //quantidadeDeDólaresComprados

    public static double amountToBePaidInReais() { //ValorASerPagoEmReais
        // 6% de imposto sobre o valor convertido
        double percentage = priceDollar * amountOfDollarsPurchased * 0.06;
        return percentage + (priceDollar * amountOfDollarsPurchased);
    }

}
