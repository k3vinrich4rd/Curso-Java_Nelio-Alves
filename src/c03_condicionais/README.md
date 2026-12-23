# 03 · Condicionais

[← Operadores e Math](../c02_operadores/README.md) · [índice](../../README.md) · [Repetição →](../c04_repeticao/README.md)

## 🎯 Em 30 segundos
Condicionais escolhem qual bloco roda. **Analogia:** um porteiro com uma lista de regras: lê de cima para baixo e, na primeira que combinar, deixa passar e ignora o resto.

```mermaid
flowchart TD
  I["hours"] --> A{"hours < 12?"}
  A -- sim --> M["Good Morning"]
  A -- não --> B{"hours < 18?"}
  B -- sim --> T["Good Afternoon"]
  B -- não --> N["Good Evening"]
```

## ✍️ Sintaxe para copiar
```java
int hora = 15;
if (hora < 12) {                 // condição boolean entre parênteses
    System.out.println("Bom dia");
} else if (hora < 18) {          // só testa se a de cima falhou
    System.out.println("Boa tarde");
} else {                         // nenhuma combinou
    System.out.println("Boa noite");
}

String turno = (hora < 12) ? "manhã" : "tarde";   // ternário

int dia = 2;
switch (dia) {
    case 1:
        System.out.println("Domingo");
        break;                   // sem break, cai no próximo case
    default:
        System.out.println("Outro dia");
}

String nome = switch (dia) {     // forma moderna (Java 14+): devolve valor, sem break
    case 1 -> "Domingo";
    case 2 -> "Segunda";
    default -> "Outro dia";
};
```

## ❌ Sem × ✅ Com
```java
// ❌ ifs soltos: nota 90 imprime as duas mensagens
int nota = 90;
if (nota >= 60) System.out.println("Aprovado");
if (nota >= 80) System.out.println("Ótimo");
```
```java
// ✅ uma cadeia, da regra mais restrita para a mais larga
int nota = 90;
if (nota >= 80) {
    System.out.println("Ótimo");
} else if (nota >= 60) {
    System.out.println("Aprovado");
}
```

## ⚠️ Erros comuns
- **`==` em String** compara se é o mesmo objeto. Use `equals` / `equalsIgnoreCase`.
- **`if (x == 1);`** com ponto e vírgula encerra o `if` ali.
- **Esquecer o `break`** no `switch` tradicional.
- **Ordem errada das faixas**: testar `>= 60` antes de `>= 80` nunca chega ao segundo.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [EstruturaCondicionalComposta](exemplos/EstruturaCondicionalComposta.java) | if / else: dois caminhos. |
| [EstruturaCondicionalEncadeada](exemplos/EstruturaCondicionalEncadeada.java) | if dentro de else: três caminhos. |
| [EstruturaCondicionalEncadeada2](exemplos/EstruturaCondicionalEncadeada2.java) | Cadeia if / else if / else. |
| [EstruturaCondicionalSimples](exemplos/EstruturaCondicionalSimples.java) | if sem else. |
| [RealOuFalso](exemplos/RealOuFalso.java) | Condições compostas com && e uma segunda chance de digitar. |
| [SwitchCase](exemplos/SwitchCase.java) | switch / case: escolher entre valores fixos. |
| [Ternaria](exemplos/Ternaria.java) | Operador ternário: condição ? valorSeVerdadeiro : valorSeFalso. |

**Exercícios**

| Classe | O que mostra |
|---|---|
| [Ex01_Negativo](exercicios/Ex01_Negativo.java) | if/else simples. |
| [Ex02_ParOuImpar](exercicios/Ex02_ParOuImpar.java) | resto da divisão (%). |
| [Ex03_Multiplos](exercicios/Ex03_Multiplos.java) | operador \|\| (ou). Atenção: se um valor for 0, o % lança ArithmeticException. |
| [Ex04_DuracaoDoJogo](exercicios/Ex04_DuracaoDoJogo.java) | condição para virar o dia. |
| [Ex05_ContaDaLanchonete](exercicios/Ex05_ContaDaLanchonete.java) | cadeia de else if. Código fora de 1 a 4 é cobrado como o item 5. |
| [Ex06_Intervalo](exercicios/Ex06_Intervalo.java) | ordem das condições em faixas de valores. |
| [Ex07_Quadrante](exercicios/Ex07_Quadrante.java) | condições compostas com && e casos especiais primeiro. |
| [Ex08_ImpostoDeRenda](exercicios/Ex08_ImpostoDeRenda.java) | cálculo por faixas, somando o imposto das faixas anteriores. |

**Exercícios › Versão melhorada**

| Classe | O que mostra |
|---|---|
| [Ex01_Negativo](exercicios/versao_melhorada/Ex01_Negativo.java) | try-with-resources e catch. |
| [Ex02_ParOuImpar](exercicios/versao_melhorada/Ex02_ParOuImpar.java) | par ou ímpar com tratamento de entrada inválida. |
| [Ex03_Multiplos](exercicios/versao_melhorada/Ex03_Multiplos.java) | múltiplos com mensagens e tratamento de erro. |
| [Ex04_DuracaoDoJogo](exercicios/versao_melhorada/Ex04_DuracaoDoJogo.java) | validar faixa de horas e sair cedo com return. |
| [Ex05_ContaDaLanchonete](exercicios/versao_melhorada/Ex05_ContaDaLanchonete.java) | validar antes de calcular; switch dentro de método. |
| [Ex06_Intervalo](exercicios/versao_melhorada/Ex06_Intervalo.java) | faixas de valores com tratamento de erro. |
| [Ex07_Quadrante](exercicios/versao_melhorada/Ex07_Quadrante.java) | quadrantes com mensagens de entrada. |
| [Ex08_ImpostoDeRenda](exercicios/versao_melhorada/Ex08_ImpostoDeRenda.java) | separar o cálculo do imposto em um método. |

**Treino**

| Classe | O que mostra |
|---|---|
| [Treino1_NotaFinal](treino/Treino1_NotaFinal.java) | somar notas e avisar reprovação. |
| [Treino2_Bhaskara](treino/Treino2_Bhaskara.java) | validar antes de calcular (a = 0 e delta negativo). |
| [Treino3_MenorDeTres](treino/Treino3_MenorDeTres.java) | comparar três valores, inclusive com empate. |
| [Treino4_ContaDeTelefone](treino/Treino4_ContaDeTelefone.java) | cobrar só o excedente de 100 minutos. |

## 🧠 Teste rápido
**1.** Com `int x = 10;`, o que imprime `if (x > 5) System.out.print("A"); else if (x > 8) System.out.print("B");`?
A) `A` · B) `B` · C) `AB` · D) nada
<details><summary>Resposta</summary>

**A.** A primeira condição verdadeira vence; o `else if` nem é testado.
</details>

**2.** `int d = 1; switch (d) { case 1: System.out.print("um "); case 2: System.out.print("dois "); break; default: System.out.print("outro"); }` imprime:
A) `um` · B) `um dois` · C) `um dois outro` · D) erro
<details><summary>Resposta</summary>

**B.** Sem `break` no `case 1`, cai no `case 2`.
</details>

**3.** Quanto vale `(15.0 < 20.0) ? 15.0 * 0.1 : 15.0 * 0.05`?
A) `0.75` · B) `1.5` · C) `15.0` · D) `true`
<details><summary>Resposta</summary>

**B.** A condição é verdadeira, então vale a primeira expressão.
</details>

---
[← Operadores e Math](../c02_operadores/README.md) · [índice](../../README.md) · [Repetição →](../c04_repeticao/README.md)
