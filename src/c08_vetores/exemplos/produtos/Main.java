package c08_vetores.exemplos.produtos;

import java.util.Scanner;

/**
 * Vetor de objetos: cada posição guarda uma referência.
 * <p>Por que: new Product[n] cria as "gavetas", não os produtos.
 * <p>Observe: no fim sai o preço médio.
 */
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of products you would like to average values for: ");
        int n = input.nextInt();
        // todas as posições começam com null
        Product[] averageProductPrices = new Product[n];

        for (int i = 0; i < averageProductPrices.length; i++) {
            // limpa o Enter deixado pela leitura anterior
            input.nextLine();
            System.out.print("Enter name " + (i + 1) + "º product: ");
            String nameProduct = input.nextLine();
            System.out.print("Enter price " + (i + 1) + "º product: ");
            double priceProduct = input.nextDouble();
            // aqui o objeto é criado; antes disso, usar a posição daria NullPointerException
            averageProductPrices[i] = new Product(nameProduct, priceProduct);
        }

        double sum = 0;

        for (int i = 0; i < averageProductPrices.length; i++) {
            sum += averageProductPrices[i].getPrice();
        }

        double averageProducts = sum / averageProductPrices.length;
        System.out.printf("\nAVERAGE PRICE = %.2f ", averageProducts);

        input.close();
    }

}
