# 13 · Exercícios básicos

[← Enum e composição](../c12_enum_e_composicao/README.md) · [índice](../../README.md)

## 🎯 Em 30 segundos
Dezoito programas curtos para aquecer: ler, calcular, decidir e mostrar. **Analogia:** escalas no piano: repetir o simples até a sintaxe sair sem pensar.

A lista completa de enunciados (com os que ainda não foram feitos, do 19 em diante) está em [`ENUNCIADOS.md`](ENUNCIADOS.md).

## ✍️ Sintaxe para copiar
```java
Scanner sc = new Scanner(System.in);      // esqueleto: ler -> calcular -> mostrar
System.out.print("Enter a number: ");
int numero = sc.nextInt();
int sucessor = numero + 1;
System.out.println("Successor: " + sucessor);
sc.close();
```

## ❌ Sem × ✅ Com
```java
// ❌ troca sem auxiliar: os dois ficam iguais
int x = 1, y = 2;
x = y;
y = x;
```
```java
// ✅
int x = 1, y = 2;
int troca = x;
x = y;
y = troca;
```

## ⚠️ Erros comuns
- **`nextInt()` recebendo texto**: `InputMismatchException`.
- **`next()` para endereço ou nome com espaço**: use `nextLine()`.
- **`==` em String**: use `equals`.

## 📂 Classes

| Classe | O que mostra |
|---|---|
| [Ex01_NomeCompleto](Ex01_NomeCompleto.java) | nome, em várias linhas. |
| [Ex02_Sucessor](Ex02_Sucessor.java) | somar 1 a um número. |
| [Ex03_Antecessor](Ex03_Antecessor.java) | subtrair 1 de um número. |
| [Ex04_Multiplicacao](Ex04_Multiplicacao.java) | multiplicação de dois int. |
| [Ex05_DiasVividos](Ex05_DiasVividos.java) | conta simples (idade x 365, sem anos bissextos). |
| [Ex06_RestoDaDivisao](Ex06_RestoDaDivisao.java) | operador %. |
| [Ex07_ReajusteDeSalario](Ex07_ReajusteDeSalario.java) | porcentagem com double. |
| [Ex08_DolarParaReal](Ex08_DolarParaReal.java) | conversão com taxa fixa. |
| [Ex09_TrocaDeValores](Ex09_TrocaDeValores.java) | variável auxiliar para trocar valores. |
| [Ex10_Saudacao](Ex10_Saudacao.java) | nextLine e concatenação. |
| [Ex11_RepetirFrase](Ex11_RepetirFrase.java) | ler e repetir uma frase. |
| [Ex12_Formulario](Ex12_Formulario.java) | várias leituras e saída em uma linha. |
| [Ex13_PositivoOuNegativo](Ex13_PositivoOuNegativo.java) | if/else (o zero cai em "positive"). |
| [Ex14_NumerosIguais](Ex14_NumerosIguais.java) | comparação com ==, correta para int. |
| [Ex15_MaiorNumero](Ex15_MaiorNumero.java) | comparar dois double (se forem iguais, cai no else). |
| [Ex16_ParOuImpar](Ex16_ParOuImpar.java) | resto da divisão por 2. |
| [Ex17_BoasVindas](Ex17_BoasVindas.java) | char com \|\| para aceitar maiúscula e minúscula. |
| [Ex18_DentroDoIntervalo](Ex18_DentroDoIntervalo.java) | condição de intervalo com \|\|. |

## 🧠 Teste rápido
**1.** `int n = 7; System.out.println(n % 2 == 0 ? "even" : "odd");` imprime:
A) `even` · B) `odd` · C) `1` · D) `false`
<details><summary>Resposta</summary>

**B.** `7 % 2` é 1.
</details>

**2.** `int x = 1, y = 2; x = y; y = x;` deixa:
A) `x=2 y=1` · B) `x=1 y=1` · C) `x=2 y=2` · D) `x=1 y=2`
<details><summary>Resposta</summary>

**C.** O valor antigo de `x` se perdeu.
</details>

**3.** `char c = 'm'; System.out.println(c == 'M' || c == 'm');`
A) `true` · B) `false` · C) `m` · D) não compila
<details><summary>Resposta</summary>

**A.** A segunda comparação é verdadeira.
</details>

---
[← Enum e composição](../c12_enum_e_composicao/README.md) · [índice](../../README.md)
