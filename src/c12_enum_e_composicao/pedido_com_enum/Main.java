package c12_enum_e_composicao.pedido_com_enum;

import c12_enum_e_composicao.pedido_com_enum.enums.OrderStatus;
import java.util.Date;

/**
 * Usar enum e converter texto para enum.
 * <p>Por que: o texto pode vir do teclado, de arquivo ou do banco.
 * <p>Observe: os1 e os2 imprimem DELIVERED.
 */
public class Main {
    public static void main(String[] args) {
        Order order = new Order(1080, new Date(), OrderStatus.PENDING_PAYMENT);
        System.out.println(order);

        OrderStatus os1 = OrderStatus.DELIVERED;
        // o texto precisa ser idêntico ao nome; senão lança IllegalArgumentException
        OrderStatus os2 = OrderStatus.valueOf("DELIVERED");

        System.out.println(os1);
        System.out.println(os2);
    }

}
