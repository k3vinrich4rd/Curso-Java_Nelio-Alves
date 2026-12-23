# 05 · Strings

[← Repetição](../c04_repeticao/README.md) · [índice](../../README.md) · [Funções →](../c06_funcoes/README.md)

## 🎯 Em 30 segundos
`String` é texto, e é **imutável**: todo método devolve um texto novo. **Analogia:** uma foto. Para "editar", tira-se outra foto; a original continua igual.

```mermaid
flowchart LR
  V["s"] --> A["'abc'"]
  V2["t = s.toUpperCase()"] --> B["'ABC' (objeto novo)"]
  A -. não muda .- A
```

## ✍️ Sintaxe para copiar
```java
String s = "  Java Basico  ";
s.length();                       // 15 (conta os espaços)
s.trim();                         // "Java Basico"
s.toUpperCase();                  // maiúsculas
s.toLowerCase();                  // minúsculas
s.substring(2);                   // do índice 2 até o fim
s.substring(2, 6);                // "Java" (o fim NÃO entra)
s.charAt(2);                      // 'J'
s.indexOf("a");                   // primeira posição, ou -1
s.lastIndexOf("a");               // última posição, ou -1
s.replace("Java", "Kotlin");      // texto novo
s.contains("Basico");             // true
s.equals("java");                 // compara o conteúdo
s.equalsIgnoreCase("java");       // ignora maiúsculas
s.isBlank();                      // só espaços?
String[] partes = s.trim().split(" ");            // ["Java", "Basico"]
String junto = String.join("-", partes);          // "Java-Basico"
String formatado = String.format("%.2f", 3.14159);
int numero = Integer.parseInt("42");
String texto = String.valueOf(numero);

StringBuilder sb = new StringBuilder();           // para montar texto em laço
sb.append("a").append("b");
```

## ❌ Sem × ✅ Com
```java
// ❌ o resultado é jogado fora
String nome = "ana";
nome.toUpperCase();
System.out.println(nome);   // ana
```
```java
// ✅ guarde o que o método devolve
String nome = "ana";
nome = nome.toUpperCase();
System.out.println(nome);   // ANA
```

## ⚠️ Erros comuns
- **`==` em String**: compara referência. Use `equals`.
- **`NullPointerException`**: chamar método em variável `null`. `"s".equals(variavel)` é seguro.
- **`StringIndexOutOfBoundsException`**: `charAt(length())`; o último índice é `length() - 1`.
- **`split(".")`** não separa por ponto: o argumento é expressão regular. Use `split("\\.")`.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [ManipulandoString](exemplos/ManipulandoString.java) | Principais métodos de String. |
| [Split](exemplos/Split.java) | split: quebrar uma String em um vetor. |

## 🧠 Teste rápido
**1.** `"abcdef".substring(1, 4)` devolve:
A) `abcd` · B) `bcd` · C) `bcde` · D) `abc`
<details><summary>Resposta</summary>

**B.** Começa no índice 1 e para antes do 4.
</details>

**2.** `String a = new String("oi"); String b = "oi";` — `a == b` e `a.equals(b)` dão:
A) `true true` · B) `true false` · C) `false true` · D) `false false`
<details><summary>Resposta</summary>

**C.** São objetos diferentes com o mesmo conteúdo.
</details>

**3.** `"banana".indexOf("x")` devolve:
A) `0` · B) `-1` · C) `null` · D) exceção
<details><summary>Resposta</summary>

**B.** `-1` significa "não achei".
</details>

---
[← Repetição](../c04_repeticao/README.md) · [índice](../../README.md) · [Funções →](../c06_funcoes/README.md)
