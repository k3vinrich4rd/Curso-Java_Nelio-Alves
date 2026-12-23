package c07_poo.introducao.produto;

/**
 * Classe com atributos, métodos que mudam o estado e toString.
 * <p>Por que: o próprio objeto sabe calcular o estoque e se descrever.
 * <p>Observe: this.quantity é o atributo; quantity é o parâmetro.
 */
public class Product {

    public String name;
    public double price;
    public int quantity;

    public double totalValueInStock() {
        return price * quantity;
    }

    public void addProducts(int quantity) {
        this.quantity += quantity; //Para somar produtos novos a uma quantidade já existente no estoque

    }

    public void removeProducts(int quantity) {
        this.quantity -= quantity; //Para remover produtos novos a uma quantidade já existente no estoque
    }

    // chamado sozinho quando o objeto é concatenado ou impresso
    public String toString() {
        return name + ", $ "
                + String.format("%.2f", price) + ", "
                + quantity
                + " units, Total: $ "
                + String.format("%.2f", totalValueInStock());
    }
}
