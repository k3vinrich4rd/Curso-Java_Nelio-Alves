package c09_listas.exemplos;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * List / ArrayList: inserir, remover, buscar e filtrar.
 * <p>Por que: diferente do vetor, a lista cresce e diminui.
 * <p>Observe: o tamanho impresso é 5; depois do removeIf somem os nomes com K.
 */
public class ListaDeNomes {
    public static void main(String[] args) {

        // declare pela interface (List), crie pela implementação (ArrayList)
        List<String> list = new ArrayList<>();
        list.add("Kevin Richard");
        list.add("Vilma Regiane");
        list.add("Carlos Eduardo");
        list.add("Ketelyn Mayara");
        list.add("Jhonatan Tavares");

        // insere na posição 2 e empurra os seguintes
        list.add(2, "Marli Candido");
        // remove pelo conteúdo; remove(int) removeria pela posição
        list.remove("Marli Candido");

        System.out.println(list.size());

        for (String names : list) {
            System.out.println(names);
        }
        System.out.println("------------------------------------------");
        // remove todos que passarem no teste (lambda); é o jeito seguro de remover percorrendo
        list.removeIf(names -> names.charAt(0) == 'K');
        for (String names : list) {
            System.out.println(names);
        }
        System.out.println("------------------------------------------");
        // devolve a posição ou -1 se não achar
        System.out.println("Index of Vilma Regiane: " + list.indexOf("Vilma Regiane"));
        System.out.println("Index of Kevin Richard: " + list.indexOf("Kevin Richard"));
        System.out.println("------------------------------------------");
        // stream -> filtra -> volta a ser lista
        List<String> result = list.stream().filter(names -> names.charAt(0) == 'V').collect(Collectors.toList());

        for (String names : result) {
            System.out.println(names);
        }
        System.out.println("------------------------------------------");
        // primeiro que combinar, ou null
        String name = list.stream().filter(names -> names.charAt(0) == 'V').findFirst().orElse(null);
        System.out.println(name);

        /*
        List<String> result = list.stream().filter(names -> names.charAt(0) == 'V').collect(Collectors.toList());
        Passo a passo acima:
        Converte para stream,
        faz a operação lambda e
         depois voltar para lista
         */

        /*
        stream: Aceita operações com expressões lambdas
         */

    }

}
