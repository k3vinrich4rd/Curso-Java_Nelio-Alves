# 02 · Operadores e Math

[← Entrada e saída](../c01_entrada_e_saida/README.md) · [índice](../../README.md) · [Condicionais →](../c03_condicionais/README.md)

## 🎯 Em 30 segundos
Operadores fazem contas, comparam e combinam valores; a classe `Math` traz as funções prontas. **Analogia:** os operadores de bit são uma fileira de interruptores: `&` só acende se os dois estiverem ligados, `|` se um deles estiver, `^` se forem diferentes.

```mermaid
flowchart LR
  A["89 = 01011001"] --> E["AND: 00011000 = 24"]
  B["60 = 00111100"] --> E
  A --> O["OR: 01111101 = 125"]
  B --> O
  A --> X["XOR: 01100101 = 101"]
  B --> X
```

## ✍️ Sintaxe para copiar
```java
int a = 7, b = 2;
int soma = a + b, sub = a - b, mult = a * b;
int div = a / b;                 // 3   (int / int joga fora as casas)
int resto = a % b;               // 1
double exata = (double) a / b;   // 3.5 (cast antes de dividir)
a += 5;                          // a = a + 5
a++;                             // soma 1

boolean ok = a > b && b != 0;    // && (e)   || (ou)   ! (não)
int bits = a & b;                // & | ^ trabalham bit a bit

double raiz = Math.sqrt(25.0);   // 5.0
double pot = Math.pow(2, 10);    // 1024.0
double abs = Math.abs(-5.0);     // 5.0
long arred = Math.round(2.5);    // 3
int maior = Math.max(a, b);
```

## ❌ Sem × ✅ Com
```java
// ❌ divisão inteira: media = 7.0
int n1 = 7, n2 = 8;
double media = (n1 + n2) / 2;
```
```java
// ✅ 7.5
int n1 = 7, n2 = 8;
double media = (n1 + n2) / 2.0;
```

## ⚠️ Erros comuns
- **Divisão inteira**: `7 / 2` é `3`.
- **Precedência**: `a + b / 2` divide só o `b`. Use `(a + b) / 2`.
- **Divisão por zero**: com `int`, `ArithmeticException`; com `double`, dá `Infinity` ou `NaN`, sem erro.
- **Ímpar negativo**: `-7 % 2` é `-1`. Teste `n % 2 != 0`, não `== 1`.
- **`^` não é potência**: é OU exclusivo. Potência é `Math.pow`.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [FuncoesMatematicas](exemplos/FuncoesMatematicas.java) | Funções matemáticas da classe Math. |
| [FuncoesMatematicasJavas](exemplos/FuncoesMatematicasJavas.java) | Math.sqrt, Math.pow e Math.abs com a saída explicada. |
| [OperadorBitWise](exemplos/OperadorBitWise.java) | Operadores bit a bit: & (E), \| (OU) e ^ (OU exclusivo). |
| [VerificandoUmBit](exemplos/VerificandoUmBit.java) | Testar se um bit específico está ligado usando uma máscara. |

## 🧠 Teste rápido
**1.** Quanto vale `7 / 2`?
A) `3.5` · B) `3` · C) `4` · D) `1`
<details><summary>Resposta</summary>

**B.** Os dois são `int`, então o resultado é `int`.
</details>

**2.** Quanto vale `2 ^ 3`?
A) `8` · B) `6` · C) `1` · D) `5`
<details><summary>Resposta</summary>

**C.** `^` é XOR: `10 ^ 11 = 01`.
</details>

**3.** O que imprime `System.out.println(1 + 2 + "3" + 4 + 5);`?
A) `15` · B) `3345` · C) `12345` · D) `339`
<details><summary>Resposta</summary>

**B.** Da esquerda para a direita: `1+2 = 3`; depois de entrar uma String, o resto é concatenação.
</details>

---
[← Entrada e saída](../c01_entrada_e_saida/README.md) · [índice](../../README.md) · [Condicionais →](../c03_condicionais/README.md)
