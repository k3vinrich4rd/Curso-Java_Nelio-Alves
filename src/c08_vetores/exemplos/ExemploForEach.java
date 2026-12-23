package c08_vetores.exemplos;

/**
 * for-each em vetores.
 * <p>Por que: quando só se quer ler todos os elementos.
 * <p>Observe: imprime os nomes, uma linha em branco e os carros.
 */
public class ExemploForEach {
    public static void main(String[] args) {
        String[] cars = new String[]{"BMW", "Range Rover", "Corola", "Corsa"};
        String[] names = new String[]{"Kevin Richard", "Ketelyn", "Vilma", "Eduardo"};
        // leia: "para cada name em names"
        for (String name : names) { //Leitura: Para cada objeto name faça
            System.out.println(name);
        }
        //Or

        System.out.println();
        for (String car : cars) {
            System.out.println(car);
        }

    }
}
