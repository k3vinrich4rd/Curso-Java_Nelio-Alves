# 12 · Enum e composição

[← Data e hora](../c11_data_e_hora/README.md) · [índice](../../README.md) · [Exercícios básicos →](../c13_exercicios_basicos/README.md)

## 🎯 Em 30 segundos
`enum` é uma lista fechada de valores; composição é um objeto feito de outros (**tem um / tem vários**). **Analogia:** um pedido de lanchonete: o status só pode ser um dos do cardápio, e o pedido **tem** vários itens.

```mermaid
classDiagram
  Worker "1" --> "1" Department
  Worker "1" --> "*" HourContract
  Worker --> WorkerLevel
  Post "1" --> "*" Comment
```

## ✍️ Sintaxe para copiar
```java
enum Status { PENDENTE, PROCESSANDO, ENVIADO }

class Item {
    String nome;
    Item(String nome) { this.nome = nome; }
}

class Pedido {
    private Status status = Status.PENDENTE;
    private final List<Item> itens = new ArrayList<>(); // "tem vários": já começa criada

    public void adicionar(Item item) { itens.add(item); }   // sem setItens
    public void enviar() { status = Status.ENVIADO; }
    public boolean foiEnviado() { return status == Status.ENVIADO; } // enum compara com ==
}

class Exemplo {
    void usar() {
        Status s = Status.valueOf("ENVIADO");   // texto -> enum
        String texto = s.name();                // enum -> texto
        for (Status v : Status.values()) {      // todos os valores
            System.out.println(v);
        }
    }
}
```

## ❌ Sem × ✅ Com
```java
// ❌ texto livre: erro de digitação passa
String status = "ENVAIDO";
```
```java
// ✅ o compilador confere
enum Status { PENDENTE, ENVIADO }
Status status = Status.ENVIADO;
```

## ⚠️ Erros comuns
- **`valueOf` com texto diferente** (até a caixa): `IllegalArgumentException`.
- **Lista da composição sem `new ArrayList<>()`**: `NullPointerException` no primeiro `add`.
- **Criar `setContracts`**: permite trocar a lista inteira; exponha só `add` e `remove`.

## 📂 Classes

**contratos do trabalhador**

| Classe | O que mostra |
|---|---|
| [Department](contratos_do_trabalhador/Department.java) | Departamento: a parte "um" da composição. |
| [HourContract](contratos_do_trabalhador/HourContract.java) | Contrato por hora: data, valor e quantidade de horas. |
| [Main](contratos_do_trabalhador/Main.java) | Resolvido: calcular o ganho de um trabalhador em um mês. |
| [Worker](contratos_do_trabalhador/Worker.java) | Composição: um Worker TEM um Department e VÁRIOS HourContract. |

**contratos do trabalhador › enums**

| Classe | O que mostra |
|---|---|
| [WorkerLevel](contratos_do_trabalhador/enums/WorkerLevel.java) | enum do nível do trabalhador. |

**exercicio pedido em aberto**

| Classe | O que mostra |
|---|---|
| [Cliente](exercicio_pedido_em_aberto/Cliente.java) | esqueleto da classe de cliente; ainda sem atributos. |
| [Main](exercicio_pedido_em_aberto/Main.java) | exercício de fixação de composição ainda em aberto (só o esqueleto). |
| [OrdemItem](exercicio_pedido_em_aberto/OrdemItem.java) | esqueleto do item do pedido; ainda sem atributos. |
| [Order](exercicio_pedido_em_aberto/Order.java) | esqueleto do pedido; ainda sem atributos. |
| [Product](exercicio_pedido_em_aberto/Product.java) | esqueleto do produto; ainda sem atributos. |

**exercicio pedido em aberto › enums**

| Classe | O que mostra |
|---|---|
| [OrderStatus](exercicio_pedido_em_aberto/enums/OrderStatus.java) | enum dos status do pedido. |

**pedido com enum**

| Classe | O que mostra |
|---|---|
| [Main](pedido_com_enum/Main.java) | Usar enum e converter texto para enum. |
| [Order](pedido_com_enum/Order.java) | Pedido que tem um status do tipo enum. |

**pedido com enum › enums**

| Classe | O que mostra |
|---|---|
| [OrderStatus](pedido_com_enum/enums/OrderStatus.java) | enum: conjunto fechado de valores. |

**postagem e comentarios**

| Classe | O que mostra |
|---|---|
| [Comment](postagem_e_comentarios/Comment.java) | Comentário de uma postagem. |
| [Main](postagem_e_comentarios/Main.java) | Resolvido: montar duas postagens com comentários e imprimir. |
| [Post](postagem_e_comentarios/Post.java) | Postagem com lista de comentários e toString montado com StringBuilder. |

## 🧠 Teste rápido
Dado `enum S { A, B }`:

**1.** `S.valueOf("a")`:
A) devolve `A` · B) devolve `null` · C) lança `IllegalArgumentException` · D) não compila
<details><summary>Resposta</summary>

**C.** O nome precisa ser idêntico.
</details>

**2.** `S.B.ordinal()` devolve:
A) `0` · B) `1` · C) `2` · D) `B`
<details><summary>Resposta</summary>

**B.** A posição começa em 0.
</details>

**3.** "Um trabalhador tem vários contratos" vira, em Java:
A) `HourContract contrato;` · B) `List<HourContract> contratos;` · C) `enum` · D) `static HourContract`
<details><summary>Resposta</summary>

**B.** "Tem vários" é uma lista.
</details>

---
[← Data e hora](../c11_data_e_hora/README.md) · [índice](../../README.md) · [Exercícios básicos →](../c13_exercicios_basicos/README.md)
