# 09 · Listas

[← Vetores](../c08_vetores/README.md) · [índice](../../README.md) · [Matrizes →](../c10_matrizes/README.md)

## 🎯 Em 30 segundos
`List` é uma sequência que **cresce e diminui**; `ArrayList` é a implementação mais usada. **Analogia:** vetor é cartela de ovos (tamanho fixo); lista é fila de padaria: entra e sai gente, e os de trás andam.

```mermaid
flowchart LR
  A["[0] Ana, [1] Caio"] -->|"add(1, Bia)"| B["[0] Ana, [1] Bia, [2] Caio"]
  B -->|"remove(0)"| C["[0] Bia, [1] Caio"]
```

## ✍️ Sintaxe para copiar
```java
List<String> lista = new ArrayList<>();   // java.util.List e java.util.ArrayList
lista.add("Ana");                         // no fim
lista.add(0, "Bia");                      // na posição
lista.get(0);                             // lê
lista.set(0, "Carla");                    // troca
lista.size();                             // quantidade (não é length)
lista.contains("Ana");                    // true
lista.indexOf("Ana");                     // posição ou -1
lista.remove("Ana");                      // por conteúdo
lista.remove(0);                          // por posição
lista.removeIf(n -> n.startsWith("K"));   // por condição

List<Integer> nums = List.of(3, 1, 2);    // lista que NÃO pode ser alterada
List<Integer> pares = nums.stream()
        .filter(n -> n % 2 == 0)          // fica só quem passa
        .toList();                        // Java 16+ (ou .collect(Collectors.toList()))
Integer achado = nums.stream()
        .filter(n -> n > 1)
        .findFirst()
        .orElse(null);                    // null se não houver
```

## ❌ Sem × ✅ Com
```java
// ❌ remover dentro do for-each: ConcurrentModificationException
List<String> nomes = new ArrayList<>(List.of("Karla", "Ana", "Bia"));
for (String n : nomes) {
    if (n.startsWith("K")) nomes.remove(n);
}
```
```java
// ✅
List<String> nomes = new ArrayList<>(List.of("Karla", "Ana", "Bia"));
nomes.removeIf(n -> n.startsWith("K"));
```

## ⚠️ Erros comuns
- **Remover da lista dentro do `for`**: exceção, ou itens pulados no `for` com índice.
- **`remove(1)` em `List<Integer>`** remove a **posição** 1. Para o número 1: `remove(Integer.valueOf(1))`.
- **`add` em `List.of(...)`**: `UnsupportedOperationException`.
- **`==` entre `Integer`** falha para valores grandes. Use `equals`.
- **Usar o resultado de `orElse(null)` sem testar**: `NullPointerException`.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [ListaDeNomes](exemplos/ListaDeNomes.java) | List / ArrayList: inserir, remover, buscar e filtrar. |

**exercicio funcionarios**

| Classe | O que mostra |
|---|---|
| [Employee](exercicio_funcionarios/Employee.java) | Funcionário com id, nome e salário encapsulados. |
| [Main](exercicio_funcionarios/Main.java) | Lista de objetos: cadastrar sem repetir id, buscar por id e aumentar salário. |

📝 [Enunciado do exercício](exercicio_funcionarios/enunciado.txt).

## 🧠 Teste rápido
**1.** `List<Integer> l = new ArrayList<>(List.of(10, 20, 30)); l.remove(1);` — sobra:
A) `[10, 20, 30]` · B) `[10, 30]` · C) `[20, 30]` · D) erro
<details><summary>Resposta</summary>

**B.** `remove(int)` usa a posição.
</details>

**2.** `new ArrayList<>(List.of("a", "b")).indexOf("z")` devolve:
A) `null` · B) `0` · C) `-1` · D) exceção
<details><summary>Resposta</summary>

**C.** Não encontrado é `-1`.
</details>

**3.** `List.of(1).add(2)`:
A) lista `[1, 2]` · B) lança exceção · C) não faz nada · D) não compila
<details><summary>Resposta</summary>

**B.** `List.of` cria lista imutável.
</details>

---
[← Vetores](../c08_vetores/README.md) · [índice](../../README.md) · [Matrizes →](../c10_matrizes/README.md)
