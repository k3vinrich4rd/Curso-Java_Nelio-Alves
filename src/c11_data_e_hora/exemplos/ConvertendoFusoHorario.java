package c11_data_e_hora.exemplos;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Converter um Instant para data e hora local de um fuso, e ler partes da data.
 * <p>Por que: o mesmo momento tem horário diferente em cada lugar.
 * <p>Observe: 01:30Z em julho vira 02:30 em Portugal; em São Paulo, 22:30 do dia anterior.
 */
public class ConvertendoFusoHorario {
    public static void main(String[] args) {

        LocalDate d04 = LocalDate.parse("2022-11-20");
        LocalDateTime d05 = LocalDateTime.parse("2022-11-20T01:30:26");
        Instant d06 = Instant.parse("2022-07-20T01:30:26Z");

        //Para converter o instant para data local considerando o fuso horário do meu pc
        // fuso configurado no computador
        LocalDate r1 = LocalDate.ofInstant(d06, ZoneId.systemDefault());
        LocalDate r2 = LocalDate.ofInstant(d06, ZoneId.of("Portugal"));

        LocalDateTime r3 = LocalDateTime.ofInstant(d06, ZoneId.systemDefault());
        LocalDateTime r4 = LocalDateTime.ofInstant(d06, ZoneId.of("Portugal"));

        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
        System.out.println("r4 = " + r4);

        // getters para pegar cada parte
        System.out.println("d04 dia = " + d04.getDayOfMonth());
        System.out.println("d04 mês = " + d04.getMonthValue());
        System.out.println("d04 ano = " + d04.getYear());
        System.out.println("d04 dia do ano = " + d04.getDayOfYear());
        System.out.println("d05 hora = " + d05.getHour());
        System.out.println("d05 minutos = " + d05.getMinute());

    }

}
