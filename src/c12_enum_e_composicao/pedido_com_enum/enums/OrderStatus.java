package c12_enum_e_composicao.pedido_com_enum.enums;

/**
 * enum: conjunto fechado de valores.
 * <p>Por que: o compilador impede status inexistente.
 * <p>Observe: os nomes são constantes, em MAIÚSCULAS.
 */
public enum OrderStatus {
    PENDING_PAYMENT, //Aguardando pagamento
    PROCESSING, //Processando
    SHIPPED, //Enviado
    DELIVERED;

}
