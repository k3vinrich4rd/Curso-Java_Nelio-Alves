package c08_vetores.exemplos.produtos;

/**
 * Classe usada como tipo de um vetor.
 * <p>Por que: nome e preço andam juntos em um objeto.
 * <p>Observe: só existe o construtor com os dois dados.
 */
public class Product {
    private String name; //Nome do produto
    private double price; // Preço do produto

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
