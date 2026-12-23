# 04 · Repetição

[← Condicionais](../c03_condicionais/README.md) · [índice](../../README.md) · [Strings →](../c05_strings/README.md)

## 🎯 Em 30 segundos
Laços repetem um bloco. **`for`** quando se sabe quantas voltas; **`while`** enquanto uma condição valer; **`do-while`** quando precisa rodar ao menos uma vez. **Analogia:** `for` é "dê 10 voltas"; `while` é "corra enquanto não chover"; `do-while` é "prove, e repita se quiser".

```mermaid
flowchart TD
  I["início: int i = 0"] --> C{"i < n?"}
  C -- sim --> B["corpo do laço"]
  B --> P["passo: i++"]
  P --> C
  C -- não --> F["segue o programa"]
```

## ✍️ Sintaxe para copiar
```java
for (int i = 0; i < 5; i++) {        // início; condição; passo
    System.out.println(i);           // 0 1 2 3 4
}

int n = 3;
while (n > 0) {                      // testa ANTES (pode nem entrar)
    System.out.println(n);
    n--;                             // sem isto, laço infinito
}

int tentativa = 0;
do {                                 // roda pelo menos uma vez
    tentativa++;
} while (tentativa < 3);             // ; no final

String[] nomes = {"Ana", "Bia"};
for (String nome : nomes) {          // for-each: sem índice
    if (nome.equals("Ana")) continue; // pula para a próxima volta
    if (nome.equals("Bia")) break;    // sai do laço
}
```

## ❌ Sem × ✅ Com
```java
// ❌ código repetido
System.out.println("Eu gosto de estudar");
System.out.println("Eu gosto de estudar");
System.out.println("Eu gosto de estudar");
```
```java
// ✅ uma linha que repete
for (int i = 0; i < 3; i++) {
    System.out.println("Eu gosto de estudar");
}
```

## ⚠️ Erros comuns
- **Errar por um**: `i < x` não inclui o `x`; `i <= x` inclui.
- **Laço infinito**: esquecer de mudar a variável testada.
- **Ler só fora do `while`**: a condição nunca muda; leia de novo no fim do corpo.
- **Acumulador no lugar errado**: `int soma = 0;` vai antes do laço; produto começa em `1`.

## 🗂️ Onde está cada laço
- [`para_for`](para_for) — `exemplos`, `exercicios`, `treino` e `teste_de_mesa`
- [`enquanto_while`](enquanto_while) — `exemplos`, `exercicios`, `treino` e `teste_de_mesa`
- [`faca_enquanto`](faca_enquanto) — do-while, com a versão adequada e a inadequada

## 📂 Classes

**for › Exemplos**

| Classe | O que mostra |
|---|---|
| [ContagemRegressiva](para_for/exemplos/ContagemRegressiva.java) | for decrescente, de 30 até 1. |
| [ForEach](para_for/exemplos/ForEach.java) | for-each: percorrer todos os itens sem índice. |
| [MultiplasComparacoes](para_for/exemplos/MultiplasComparacoes.java) | for com duas variáveis de controle. |
| [TabuadaFor](para_for/exemplos/TabuadaFor.java) | Tabuada com for. |

**for › Exercícios**

| Classe | O que mostra |
|---|---|
| [Ex01_Impares](para_for/exercicios/Ex01_Impares.java) | for com filtro por if. |
| [Ex02_DentroEForaDoIntervalo](para_for/exercicios/Ex02_DentroEForaDoIntervalo.java) | dois contadores dentro do laço. |
| [Ex03_MediaPonderada](para_for/exercicios/Ex03_MediaPonderada.java) | repetir um cálculo para N casos. |
| [Ex04_Divisao](para_for/exercicios/Ex04_Divisao.java) | evitar divisão por zero e usar cast para não fazer divisão inteira. |
| [Ex05_Fatorial](para_for/exercicios/Ex05_Fatorial.java) | acumulador de produto (começa em 1). Atenção: int estoura a partir de 13. |
| [Ex06_Divisores](para_for/exercicios/Ex06_Divisores.java) | testar todos os candidatos com %. |
| [Ex07_QuadradoECubo](para_for/exercicios/Ex07_QuadradoECubo.java) | várias contas por volta do laço. |

**for › Treino**

| Classe | O que mostra |
|---|---|
| [NumeroMagico](para_for/treino/NumeroMagico.java) | percorrer os caracteres de uma String e somar os dígitos. |
| [Treino1_Soma](para_for/treino/Treino1_Soma.java) | acumulador de soma com N leituras. |
| [Treino3_Decrescente](para_for/treino/Treino3_Decrescente.java) | for de 5 até 1. |

**for › Teste de mesa**

| Classe | O que mostra |
|---|---|
| [Exercicio1](para_for/teste_de_mesa/Exercicio1.java) | teste de mesa: anote x, y e i antes de rodar. |
| [Exercicio2](para_for/teste_de_mesa/Exercicio2.java) | teste de mesa: acompanhe as três variáveis. |
| [Exercicio3](para_for/teste_de_mesa/Exercicio3.java) | teste de mesa com acumulador. |
| [Teste1](para_for/teste_de_mesa/Teste1.java) | teste de mesa: preveja a saída antes de rodar. |

**while › Exemplos**

| Classe | O que mostra |
|---|---|
| [SomaAteZero](enquanto_while/exemplos/SomaAteZero.java) | while com valor sentinela: soma até digitarem 0. |

**while › Exercícios**

| Classe | O que mostra |
|---|---|
| [Ex01_SenhaValida](enquanto_while/exercicios/Ex01_SenhaValida.java) | repetir até acertar a senha. |
| [Ex02_Quadrantes](enquanto_while/exercicios/Ex02_Quadrantes.java) | while com duas condições de parada. |
| [Ex04_VinteVezes](enquanto_while/exercicios/Ex04_VinteVezes.java) | contador no while. |
| [Ex07_ContagemDeDezAZero](enquanto_while/exercicios/Ex07_ContagemDeDezAZero.java) | contagem regressiva; o decremento vem antes do println, por isso sai de 10 a 0. |
| [Ex10_ValidaEntreUmESeis](enquanto_while/exercicios/Ex10_ValidaEntreUmESeis.java) | repetir até a entrada passar na validação. Atenção: só testa o mínimo do primeiro e o máximo do segundo. |
| [Ex11_UmACinquenta](enquanto_while/exercicios/Ex11_UmACinquenta.java) | contador de 1 a 50. |
| [Ex12_NomeAteSair](enquanto_while/exercicios/Ex12_NomeAteSair.java) | sentinela em texto com equalsIgnoreCase (nunca compare String com ==). |

**while › Treino**

| Classe | O que mostra |
|---|---|
| [Treino1_CrescenteOuDecrescente](enquanto_while/treino/Treino1_CrescenteOuDecrescente.java) | ler pares até serem iguais. |
| [Treino3_UmACem](enquanto_while/treino/Treino3_UmACem.java) | contador de 1 a 100. |

**while › Teste de mesa**

| Classe | O que mostra |
|---|---|
| [Exercicio1](enquanto_while/teste_de_mesa/Exercicio1.java) | teste de mesa com while. |
| [Exercicio2](enquanto_while/teste_de_mesa/Exercicio2.java) | teste de mesa: duas variáveis mudando até a condição ficar falsa. |

**do-while**

| Classe | O que mostra |
|---|---|
| [ExemploAdequado](faca_enquanto/ExemploAdequado.java) | do-while: executa primeiro e testa depois. |
| [ExemploInadequado](faca_enquanto/ExemploInadequado.java) | O mesmo conversor feito com while (maneira inadequada). |

## 🧠 Teste rápido
**1.** `for (int i = 0; i < 4; i++) System.out.print(i);` imprime:
A) `1234` · B) `0123` · C) `01234` · D) `123`
<details><summary>Resposta</summary>

**B.** Começa em 0 e para antes de 4.
</details>

**2.** `int x = 10; do { x++; } while (x < 5);` — quanto vale `x` depois?
A) `10` · B) `11` · C) `5` · D) laço infinito
<details><summary>Resposta</summary>

**B.** O `do` executa uma vez antes de testar.
</details>

**3.** `int x = 2, y = 10; while (x < y) { x *= 2; y += 1; }` — quantas voltas?
A) 2 · B) 3 · C) 4 · D) 5
<details><summary>Resposta</summary>

**B.** (2,10) → (4,11) → (8,12) → (16,13): três voltas.
</details>

---
[← Condicionais](../c03_condicionais/README.md) · [índice](../../README.md) · [Strings →](../c05_strings/README.md)
