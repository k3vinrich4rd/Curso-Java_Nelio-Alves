# 01 · Entrada e saída

[índice](../../README.md) · [Operadores e Math →](../c02_operadores/README.md)

## 🎯 Em 30 segundos
`System.out` escreve na tela e `Scanner` lê o teclado. **Analogia:** o Scanner é um atendente com uma esteira de texto: cada `next...()` tira da esteira só o pedaço que pediu. O que sobrar (inclusive o Enter) fica lá para o próximo pedido.

```mermaid
flowchart LR
  T["teclado: 25 Enter"] --> B["buffer: '25' + fim de linha"]
  B -->|"nextInt()"| N["25"]
  B --> R["sobra: fim de linha"]
  R -->|"nextLine()"| V["texto vazio"]
```

## ✍️ Sintaxe para copiar
```java
Locale.setDefault(Locale.US);            // ponto como separador decimal (antes do Scanner)
Scanner sc = new Scanner(System.in);     // import java.util.Scanner;
String palavra = sc.next();              // uma palavra (para no espaço)
int idade = sc.nextInt();                // número inteiro
double altura = sc.nextDouble();         // número real
char letra = sc.next().charAt(0);        // um caractere
sc.nextLine();                           // limpa o Enter que sobrou
String frase = sc.nextLine();            // a linha inteira

System.out.print("sem quebra");
System.out.println("com quebra");
System.out.printf("%s tem %d anos e mede %.2f%n", palavra, idade, altura);
sc.close();
```
`%s` texto · `%d` inteiro · `%.2f` real com 2 casas · `%c` caractere · `%n` quebra de linha · `%%` o sinal de %.

## ❌ Sem × ✅ Com
```java
// ❌ nextLine logo depois de nextInt: nome fica vazio
Scanner sc = new Scanner(System.in);
int id = sc.nextInt();
String nome = sc.nextLine();
```
```java
// ✅ limpe o Enter antes
Scanner sc = new Scanner(System.in);
int id = sc.nextInt();
sc.nextLine();
String nome = sc.nextLine();
```

## ⚠️ Erros comuns
- **`nextLine()` depois de `nextInt()`/`nextDouble()`/`next()`**: lê o resto vazio da linha.
- **Locale**: em computador pt-BR, `nextDouble()` espera `2,5`; digitar `2.5` lança `InputMismatchException`.
- **`%d` com `double`** (ou `%.2f` com `int`): `IllegalFormatConversionException`.
- **Fechar o Scanner cedo demais**: ler depois de `close()` lança `IllegalStateException`.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [Char](exemplos/Char.java) | Ler um único caractere (char). |
| [LendoDadosNaMesmaLinha](exemplos/LendoDadosNaMesmaLinha.java) | Ler vários dados digitados na mesma linha, separados por espaço. |
| [ParaLerUmTextoAteAQuebraDeLinha](exemplos/ParaLerUmTextoAteAQuebraDeLinha.java) | A armadilha do nextLine() depois de nextInt(). |
| [ScannerExemplo](exemplos/ScannerExemplo.java) | Ler texto do teclado com Scanner. |
| [SeparadorUSA](exemplos/SeparadorUSA.java) | Locale: ponto ou vírgula como separador decimal. |
| [UtilizandoScannerChar](exemplos/UtilizandoScannerChar.java) | Ler um char com next().charAt(0). |
| [UtilizandoScannerComQuebraDeLinha](exemplos/UtilizandoScannerComQuebraDeLinha.java) | Misturar nextInt() com nextLine(). |
| [UtilizandoScannerDouble](exemplos/UtilizandoScannerDouble.java) | Ler um número real com nextDouble(). |
| [UtilizandoScannerInt](exemplos/UtilizandoScannerInt.java) | Ler um número inteiro com nextInt(). |
| [UtilizandoScannerSemQuebraDeLinha](exemplos/UtilizandoScannerSemQuebraDeLinha.java) | Ler String, int e double em sequência, sem nextLine(). |
| [UtilizandoScannerString](exemplos/UtilizandoScannerString.java) | Ler uma palavra com next(). |

**Exercícios**

| Classe | O que mostra |
|---|---|
| [Debug](exercicios/Debug.java) | depurar um cálculo passo a passo no IntelliJ (área de um terreno e preço). |
| [Ex01_Soma](exercicios/Ex01_Soma.java) | ler dois int e somar. |
| [Ex02_AreaDoCirculo](exercicios/Ex02_AreaDoCirculo.java) | ler double e imprimir com 4 casas. |
| [Ex03_DiferencaDeProdutos](exercicios/Ex03_DiferencaDeProdutos.java) | expressão aritmética com quatro int. |
| [Ex04_Salario](exercicios/Ex04_Salario.java) | misturar int e double e formatar dinheiro. |
| [Ex05_ValorDasPecas](exercicios/Ex05_ValorDasPecas.java) | várias leituras e uma conta composta. |
| [Ex06_AreasGeometricas](exercicios/Ex06_AreasGeometricas.java) | fórmulas de área e printf com 3 casas. |
| [ExercicioDeFixacaoV1](exercicios/ExercicioDeFixacaoV1.java) | printf e println com %s, %.2f e %.3f; Locale. |
| [ExercicioDeFixacaoV2](exercicios/ExercicioDeFixacaoV2.java) | segunda tentativa do exercício de formatação, misturando concatenação e printf. |
| [LendoDadosNaMesmaLinha](exercicios/LendoDadosNaMesmaLinha.java) | ler String, int e double em uma linha. |

**Exercícios › Versão melhorada**

| Classe | O que mostra |
|---|---|
| [Ex01_Soma](exercicios/versao_melhorada/Ex01_Soma.java) | try-with-resources e tratamento de InputMismatchException. |
| [Ex02_AreaDoCirculo](exercicios/versao_melhorada/Ex02_AreaDoCirculo.java) | constante final, validação de valor positivo e try/catch. |
| [Ex03_DiferencaDeProdutos](exercicios/versao_melhorada/Ex03_DiferencaDeProdutos.java) | validação da entrada. Atenção: esta versão recusa zero, restrição que o enunciado não pede. |
| [Ex04_Salario](exercicios/versao_melhorada/Ex04_Salario.java) | extrair o cálculo para um método. |
| [Ex05_ValorDasPecas](exercicios/versao_melhorada/Ex05_ValorDasPecas.java) | extrair o cálculo para um método com vários parâmetros. |
| [Ex06_AreasGeometricas](exercicios/versao_melhorada/Ex06_AreasGeometricas.java) | um método por fórmula e validação. |
| [ExercicioDeFixacao](exercicios/versao_melhorada/ExercicioDeFixacao.java) | montar os textos com String.format antes de imprimir. |

## 🧠 Teste rápido
**1.** A entrada é `Ana Maria` e Enter. O que `sc.next()` devolve?
A) `Ana Maria` · B) `Ana` · C) `Maria` · D) texto vazio
<details><summary>Resposta</summary>

**B.** `next()` para no primeiro espaço. Para a linha toda, `nextLine()`.
</details>

**2.** O que imprime `System.out.printf(Locale.US, "%.2f", 2.0 / 3);`?
A) `0.66` · B) `0.6666` · C) `0.67` · D) `0,67`
<details><summary>Resposta</summary>

**C.** `%.2f` arredonda para duas casas, e `Locale.US` usa ponto.
</details>

**3.** Depois de `sc.nextInt()`, o que o próximo `sc.nextLine()` lê, se o número foi digitado sozinho na linha?
A) a linha seguinte · B) o número de novo · C) texto vazio · D) dá erro
<details><summary>Resposta</summary>

**C.** O `nextInt()` deixou o Enter no buffer.
</details>

---
[índice](../../README.md) · [Operadores e Math →](../c02_operadores/README.md)
