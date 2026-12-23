# 08 · Vetores

[← Orientação a objetos](../c07_poo/README.md) · [índice](../../README.md) · [Listas →](../c09_listas/README.md)

## 🎯 Em 30 segundos
Vetor (array) guarda vários valores do mesmo tipo, com **tamanho fixo** e acesso por índice começando em 0. **Analogia:** um corredor de armários numerados: a quantidade não muda, mas dá para ir direto ao número.

```mermaid
flowchart LR
  v["double[] alturas"] --> p0["[0] 1.70"] --- p1["[1] 1.83"] --- p2["[2] 1.54"]
  q["Product[] produtos"] --> r0["[0] ref"] --- r1["[1] null"]
  r0 --> o["Product: TV, 900.0"]
```
Vetor de primitivos guarda os valores; vetor de objetos guarda **referências** (começam em `null`).

## ✍️ Sintaxe para copiar
```java
int[] numeros = new int[3];            // 3 posições, todas 0
numeros[0] = 10;                       // primeira posição
String[] nomes = {"Ana", "Bia"};       // já preenchido
int tamanho = numeros.length;          // sem parênteses
int ultimo = numeros[numeros.length - 1];

for (int i = 0; i < numeros.length; i++) {   // com índice: ler e alterar
    numeros[i] = i * 2;
}
for (String nome : nomes) {                  // for-each: só ler
    System.out.println(nome);
}
Arrays.sort(numeros);                        // import java.util.Arrays;
System.out.println(Arrays.toString(numeros));
```

## ❌ Sem × ✅ Com
```java
// ❌ uma variável por valor
double a1 = 1.70, a2 = 1.83, a3 = 1.54;
```
```java
// ✅ um vetor e um laço
double[] alturas = {1.70, 1.83, 1.54};
double soma = 0;
for (double a : alturas) soma += a;
double media = soma / alturas.length;
```

## ⚠️ Erros comuns
- **Índice fora do limite**: `v[v.length]` lança `ArrayIndexOutOfBoundsException`.
- **`NullPointerException`** em vetor de objetos ainda não preenchido.
- **Imprimir o vetor direto** mostra algo como `[I@1b6d`. Use `Arrays.toString`.
- **Querer crescer o vetor**: não dá; use [lista](../c09_listas/README.md).
- **Atribuir `b = a`** não copia: os dois apontam para o mesmo vetor. Para copiar, `a.clone()`.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [ExemploForEach](exemplos/ExemploForEach.java) | for-each em vetores. |

**Exemplos › alturas**

| Classe | O que mostra |
|---|---|
| [AlturaMedia](exemplos/alturas/AlturaMedia.java) | Vetor de double: criar, preencher, somar e tirar a média. |

**Exemplos › produtos**

| Classe | O que mostra |
|---|---|
| [Main](exemplos/produtos/Main.java) | Vetor de objetos: cada posição guarda uma referência. |
| [Product](exemplos/produtos/Product.java) | Classe usada como tipo de um vetor. |

**Exercícios**

| Classe | O que mostra |
|---|---|
| [Ex01_Negativos](exercicios/Ex01_Negativos.java) | percorrer e filtrar. |
| [Ex02_SomaEMedia](exercicios/Ex02_SomaEMedia.java) | soma e média de um vetor. |
| [Ex03_Alturas](exercicios/Ex03_Alturas.java) | três vetores paralelos (mesmo índice = mesma pessoa). |
| [Ex04_AlunosAcimaDaMedia](exercicios/Ex04_AlunosAcimaDaMedia.java) | calcular a média e percorrer de novo para comparar. |
| [Ex05_NumerosPares](exercicios/Ex05_NumerosPares.java) | filtrar e contar. |
| [Ex06_PosicaoDoMaior](exercicios/Ex06_PosicaoDoMaior.java) | guardar o maior valor e o índice dele. |
| [Ex07_SomaDeVetores](exercicios/Ex07_SomaDeVetores.java) | somar posição a posição. |
| [Ex08_AbaixoDaMedia](exercicios/Ex08_AbaixoDaMedia.java) | média e segundo percurso. |
| [Ex09_MediaDosPares](exercicios/Ex09_MediaDosPares.java) | for-each, cast para double e caso sem nenhum par. |
| [Ex10_PessoaMaisVelha](exercicios/Ex10_PessoaMaisVelha.java) | maior valor em um vetor e nome em outro. |
| [Ex11_Aprovados](exercicios/Ex11_Aprovados.java) | vetores paralelos e média de duas notas (parênteses!). |
| [Ex12_DadosDasPessoas](exercicios/Ex12_DadosDasPessoas.java) | menor, maior, média condicional e contagem. Atenção: espera M ou F maiúsculos e ao menos uma mulher. |

**desafio pensionato**

| Classe | O que mostra |
|---|---|
| [Pensionato](desafio_pensionato/Pensionato.java) | Desafio: 10 quartos representados por um vetor de objetos. |
| [Rent](desafio_pensionato/Rent.java) | Classe de um aluguel: nome e e-mail do estudante. |

📝 Enunciados originais: pasta [`enunciados`](enunciados).

## 🧠 Teste rápido
**1.** Em `int[] v = new int[5];`, qual o último índice válido?
A) `5` · B) `4` · C) `1` · D) `0`
<details><summary>Resposta</summary>

**B.** Vai de 0 a `length - 1`.
</details>

**2.** `int[] a = {1, 2}; int[] b = a; b[0] = 9;` — quanto vale `a[0]`?
A) `1` · B) `9` · C) `2` · D) erro
<details><summary>Resposta</summary>

**B.** Um só vetor, duas referências.
</details>

**3.** `String[] s = new String[2];` — quanto vale `s[0]`?
A) `""` · B) `"0"` · C) `null` · D) não compila
<details><summary>Resposta</summary>

**C.** Objetos começam em `null`.
</details>

---
[← Orientação a objetos](../c07_poo/README.md) · [índice](../../README.md) · [Listas →](../c09_listas/README.md)
