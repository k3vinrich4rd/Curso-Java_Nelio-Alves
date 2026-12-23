package c12_enum_e_composicao.pedido_com_enum;

import c12_enum_e_composicao.pedido_com_enum.enums.OrderStatus;
import java.util.Date;

/**
 * Pedido que tem um status do tipo enum.
 * <p>Por que: status não é texto solto.
 * <p>Observe: o toString mostra o nome da constante.
 */
public class Order {
    private Integer id;
    private Date instant;
    private OrderStatus status;

    public Order() {

    }

    public Order(Integer id, Date instant, OrderStatus status) {
        this.id = id;
        this.instant = instant;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getInstant() {
        return instant;
    }

    public void setInstant(Date instant) {
        this.instant = instant;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", instant=" + instant +
                ", status=" + status +
                '}';
    }
}
