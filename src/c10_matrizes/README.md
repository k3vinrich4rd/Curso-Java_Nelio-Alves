# 10 · Matrizes

[← Listas](../c09_listas/README.md) · [índice](../../README.md) · [Data e hora →](../c11_data_e_hora/README.md)

## 🎯 Em 30 segundos
Matriz é um vetor de vetores: linhas e colunas. **Analogia:** uma planilha; primeiro se diz a linha, depois a coluna.

```mermaid
flowchart TD
  m["int[][] m"] --> l0["linha 0"]
  m --> l1["linha 1"]
  l0 --> a["[0][0]=1  [0][1]=2  [0][2]=3"]
  l1 --> b["[1][0]=4  [1][1]=5  [1][2]=6"]
```

## ✍️ Sintaxe para copiar
```java
int[][] m = new int[2][3];                    // 2 linhas, 3 colunas
int[][] pronta = {{1, 2, 3}, {4, 5, 6}};
int x = pronta[1][2];                         // 6 (linha 1, coluna 2)

for (int i = 0; i < m.length; i++) {          // m.length = linhas
    for (int j = 0; j < m[i].length; j++) {   // m[i].length = colunas
        m[i][j] = i + j;
    }
}
System.out.println(Arrays.deepToString(m));   // import java.util.Arrays;
```

## ❌ Sem × ✅ Com
```java
// ❌ olha o vizinho sem testar a borda: estoura na primeira coluna
int[][] m = {{1, 2}};
int j = 0;
System.out.println(m[0][j - 1]);
```
```java
// ✅ teste antes de acessar
int[][] m = {{1, 2}};
int j = 0;
if (j > 0) System.out.println(m[0][j - 1]);
```

## ⚠️ Erros comuns
- **Trocar linha com coluna** (`m[j][i]`): estoura quando a matriz não é quadrada.
- **Usar `m.length` como número de colunas**.
- **Índice de vizinho** (`i - 1`, `j + 1`) sem testar os limites.

## 📂 Classes

**Exemplos**

| Classe | O que mostra |
|---|---|
| [DiagonalENegativos](exemplos/DiagonalENegativos.java) | Matriz quadrada: diagonal principal e contagem de negativos. |

**Exercícios**

| Classe | O que mostra |
|---|---|
| [Ex01_Vizinhos](exercicios/Ex01_Vizinhos.java) | procurar um valor e olhar os vizinhos sem sair dos limites. |

## 🧠 Teste rápido
Dada `int[][] m = {{1, 2, 3}, {4, 5, 6}};`:

**1.** Quanto vale `m.length`?
A) `6` · B) `3` · C) `2` · D) `1`
<details><summary>Resposta</summary>

**C.** São duas linhas.
</details>

**2.** Quanto vale `m[1][0]`?
A) `2` · B) `4` · C) `1` · D) erro
<details><summary>Resposta</summary>

**B.** Linha 1 (a segunda), coluna 0.
</details>

**3.** `m[2][0]`:
A) `0` · B) `null` · C) `7` · D) `ArrayIndexOutOfBoundsException`
<details><summary>Resposta</summary>

**D.** Só existem as linhas 0 e 1.
</details>

---
[← Listas](../c09_listas/README.md) · [índice](../../README.md) · [Data e hora →](../c11_data_e_hora/README.md)
