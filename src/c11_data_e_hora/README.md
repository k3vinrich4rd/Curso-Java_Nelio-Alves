# 11 · Data e hora

[← Matrizes](../c10_matrizes/README.md) · [índice](../../README.md) · [Enum e composição →](../c12_enum_e_composicao/README.md)

## 🎯 Em 30 segundos
O pacote `java.time` tem um tipo para cada caso. **Analogia:** `LocalDate` é a data no calendário; `LocalDateTime` é o relógio da parede; `Instant` é o mesmo momento visto do mundo todo (UTC).

```mermaid
flowchart LR
  I["Instant 01:30Z"] -->|"zona Portugal"| P["02:30"]
  I -->|"zona America/Sao_Paulo"| S["22:30 do dia anterior"]
  T["texto 20/07/2022"] -->|"parse"| D["LocalDate"]
  D -->|"format"| T
```

## ✍️ Sintaxe para copiar
```java
LocalDate hoje = LocalDate.now();                    // import java.time.*;
LocalDateTime agora = LocalDateTime.now();
Instant momento = Instant.now();                     // UTC
LocalDate d = LocalDate.of(2022, 11, 21);
LocalDate iso = LocalDate.parse("2022-11-20");

DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy");  // java.time.format
LocalDate doTexto = LocalDate.parse("20/11/2022", br);
String texto = d.format(br);                         // "21/11/2022"

LocalDate semanaQueVem = d.plusDays(7);              // devolve OUTRO objeto
long dias = ChronoUnit.DAYS.between(d, semanaQueVem); // 7  (java.time.temporal)
Duration dur = Duration.between(agora, agora.plusHours(2));
int ano = d.getYear();
LocalDateTime local = LocalDateTime.ofInstant(momento, ZoneId.of("America/Sao_Paulo"));
```
Os nomes de fuso aceitos estão em [`fusos_disponiveis.txt`](fusos_disponiveis.txt) (ou `ZoneId.getAvailableZoneIds()`).

## ❌ Sem × ✅ Com
```java
// ❌ o resultado se perde: d continua igual
LocalDate d = LocalDate.parse("2022-11-21");
d.plusDays(7);
```
```java
// ✅
LocalDate d = LocalDate.parse("2022-11-21");
d = d.plusDays(7);
```

## ⚠️ Erros comuns
- **`MM` é mês, `mm` é minuto**; `HH` vai de 0 a 23 e `hh` de 1 a 12.
- **Texto fora do padrão**: `DateTimeParseException`.
- **`Duration.between` com `LocalDate`** compila e lança exceção; use `ChronoUnit.DAYS.between` ou `atStartOfDay()`.
- **Formatar `Instant` com padrão** sem `.withZone(...)`: exceção.
- **`java.util.Date`/`Calendar`** são a API antiga (mês começa em 0); prefira `java.time` em código novo.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [CalculosDataHora](exemplos/CalculosDataHora.java) | Somar e subtrair tempo e medir a diferença com Duration. |
| [ConvertendoFusoHorario](exemplos/ConvertendoFusoHorario.java) | Converter um Instant para data e hora local de um fuso, e ler partes da data. |
| [FormatandoDatas](exemplos/FormatandoDatas.java) | Transformar datas em texto com DateTimeFormatter. |
| [Instanciacao](exemplos/Instanciacao.java) | Criar LocalDate, LocalDateTime e Instant: agora, a partir de texto e a partir de números. |

## 🧠 Teste rápido
**1.** `LocalDate d = LocalDate.parse("2022-01-31"); d.plusDays(1); System.out.println(d);` imprime:
A) `2022-02-01` · B) `2022-01-31` · C) `2022-01-32` · D) erro
<details><summary>Resposta</summary>

**B.** Os objetos são imutáveis e o retorno foi ignorado.
</details>

**2.** Qual padrão gera `21/11/2022`?
A) `dd/mm/yyyy` · B) `DD/MM/YYYY` · C) `dd/MM/yyyy` · D) `dd-MM-yy`
<details><summary>Resposta</summary>

**C.** `mm` é minuto e `DD` é dia do ano.
</details>

**3.** Qual tipo representa um momento global, em UTC?
A) `LocalDate` · B) `LocalDateTime` · C) `Instant` · D) `Duration`
<details><summary>Resposta</summary>

**C.** `Duration` é uma quantidade de tempo, não um momento.
</details>

---
[← Matrizes](../c10_matrizes/README.md) · [índice](../../README.md) · [Enum e composição →](../c12_enum_e_composicao/README.md)
