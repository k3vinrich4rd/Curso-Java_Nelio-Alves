package c11_data_e_hora.exemplos;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Transformar datas em texto com DateTimeFormatter.
 * <p>Por que: o padrão do Java é ISO (2022-07-20); o brasileiro é dd/MM/yyyy.
 * <p>Observe: fmt3 converte o Instant para o fuso do computador; fmt5 mantém em UTC.
 */
public class FormatandoDatas {
    public static void main(String[] args) {

        LocalDate d04 = LocalDate.parse("2022-07-20");
        LocalDateTime d05 = LocalDateTime.parse("2022-07-20T01:30:26");

        //Instant não tem o método format
        Instant d06 = Instant.parse("2022-07-21T01:30:26Z");

        DateTimeFormatter fmt1 = DateTimeFormatter.ofPattern("dd/MM/yyyy"); //Para formatar data
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); // Para formatar data e hora

        //systemDefault pega o fuso horário do computador
        // obrigatório para formatar um Instant com padrão de data
        DateTimeFormatter fmt3 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").withZone(ZoneId.systemDefault()); //Considerando o fuso de Sp

        DateTimeFormatter fmt4 = DateTimeFormatter.ISO_DATE_TIME; //Data local (Sem fuso horário)
        DateTimeFormatter fmt5 = DateTimeFormatter.ISO_INSTANT; //Data global (com fuso horário)

        //Para converter a data para formato Br
        System.out.println("d04 = " + d04.format(fmt1)); //Forma de imprimir e como você quer transformar para string
        System.out.println("d04 = " + fmt1.format(d04)); //Forma de imprimir (a partir do objeto)
        System.out.println("d04 = " + d04.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))); //Forma de imprimir diferente
        System.out.println();

        System.out.println("d05 = " + d05.format(fmt1)); //Dia, mês e ano
        System.out.println("d05 = " + d05.format(fmt2)); //Dia, mês, ano e Hora
        System.out.println("d05 = " + d05.format(fmt4));
        System.out.println("d05 = " + fmt5.format(d06));
        System.out.println("d05 = " + d06);

        System.out.println();
        System.out.println("d06 = " + fmt3.format(d06));
        System.out.println("d06 = " + fmt5.format(d06));
        System.out.println("d06 = " + d06); //Outra forma de imprimir

    }
}
