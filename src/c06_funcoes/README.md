# 06 · Funções

[← Strings](../c05_strings/README.md) · [índice](../../README.md) · [Orientação a objetos →](../c07_poo/README.md)

## 🎯 Em 30 segundos
Uma função (método) é um trecho com nome que recebe parâmetros e pode devolver um valor. **Analogia:** uma receita: entram ingredientes, sai o prato, e ninguém reescreve a receita a cada vez.

```mermaid
sequenceDiagram
  participant main
  participant max
  main->>max: max(3, 9, 5)
  max-->>main: return 9
  main->>main: showResult(9)
```

## ✍️ Sintaxe para copiar
```java
// static: pode ser chamado pelo main sem criar objeto
static int soma(int a, int b) {      // tipo de retorno, nome, parâmetros
    return a + b;                    // devolve e encerra
}

static void mostrar(int valor) {     // void: não devolve nada
    System.out.println("Valor = " + valor);
}

public static void main(String[] args) {
    int r = soma(2, 3);              // guarda o retorno
    mostrar(r);
}
```

## ❌ Sem × ✅ Com
```java
// ❌ a mesma conta copiada
double a1 = 2.0 * 3.0 / 2;
double a2 = 4.0 * 5.0 / 2;
```
```java
// ✅ um lugar só para corrigir
static double areaTriangulo(double base, double altura) {
    return base * altura / 2;
}
```

## ⚠️ Erros comuns
- **Ignorar o retorno**: `soma(2, 3);` calcula e perde o valor.
- **Faltar `return` em um caminho**: não compila.
- **Achar que mudar o parâmetro muda a variável de fora**: Java passa uma **cópia** do valor. Com objetos, a cópia é da referência: alterar o objeto aparece fora; atribuir outro objeto, não.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [MaiorDeTres](exemplos/MaiorDeTres.java) | Funções (métodos static): parâmetros e retorno. |

## 🧠 Teste rápido
Para as perguntas 1 e 2: `static void dobra(int n) { n *= 2; }` e `static void zera(int[] v) { v[0] = 0; }`.

**1.** `int x = 5; dobra(x);` — quanto vale `x`?
A) `10` · B) `5` · C) `0` · D) erro
<details><summary>Resposta</summary>

**B.** A função recebeu uma cópia do número.
</details>

**2.** `int[] v = {7}; zera(v);` — quanto vale `v[0]`?
A) `7` · B) `0` · C) `null` · D) erro
<details><summary>Resposta</summary>

**B.** A cópia da referência aponta para o mesmo vetor.
</details>

**3.** O que significa `void`?
A) devolve zero · B) não devolve valor · C) devolve `null` · D) não recebe parâmetros
<details><summary>Resposta</summary>

**B.** Só executa; `return;` sem valor serve para sair antes.
</details>

---
[← Strings](../c05_strings/README.md) · [índice](../../README.md) · [Orientação a objetos →](../c07_poo/README.md)
