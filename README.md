# Java básico — manual de consulta

> 📘 Repositório de estudo · curso de Java do professor Nélio Alves · parte do caderno em [github.com/k3vinrich4rd](https://github.com/k3vinrich4rd)

Para quando a sintaxe fugir da memória: abra o capítulo, leia o conceito, copie o trecho e rode o exemplo.
Só quer o código? Vá direto para a **[cola de sintaxe](COLA_DE_SINTAXE.md)**.

## 🗺️ Trilha

```mermaid
flowchart LR
  A["01 Entrada e saída"] --> B["02 Operadores"] --> C["03 Condicionais"] --> D["04 Repetição"]
  D --> E["05 Strings"] --> F["06 Funções"] --> G["07 POO"] --> H["08 Vetores"]
  H --> I["09 Listas"] --> J["10 Matrizes"] --> K["11 Data e hora"] --> L["12 Enum e composição"]
  L --> M["13 Exercícios básicos"]
```

## 🔎 Esqueci como faz… → vá para…

| Esqueci como… | Vá para |
|---|---|
| ler do teclado, formatar com `printf` | [01 · Entrada e saída](src/c01_entrada_e_saida/README.md) |
| dividir sem perder as casas, usar `Math` | [02 · Operadores](src/c02_operadores/README.md) |
| escrever `if`, `switch`, ternário | [03 · Condicionais](src/c03_condicionais/README.md) |
| montar `for`, `while`, `do-while` | [04 · Repetição](src/c04_repeticao/README.md) |
| cortar, procurar e comparar texto | [05 · Strings](src/c05_strings/README.md) |
| criar um método com retorno | [06 · Funções](src/c06_funcoes/README.md) |
| classe, construtor, `this`, `static`, get/set | [07 · Orientação a objetos](src/c07_poo/README.md) |
| criar e percorrer um vetor | [08 · Vetores](src/c08_vetores/README.md) |
| `ArrayList`, remover, filtrar com stream | [09 · Listas](src/c09_listas/README.md) |
| linhas e colunas | [10 · Matrizes](src/c10_matrizes/README.md) |
| formatar e calcular datas | [11 · Data e hora](src/c11_data_e_hora/README.md) |
| `enum`, "tem um" e "tem vários" | [12 · Enum e composição](src/c12_enum_e_composicao/README.md) |
| praticar o básico | [13 · Exercícios básicos](src/c13_exercicios_basicos/README.md) |

Cada capítulo tem: resumo em 30 segundos, sintaxe comentada, ❌ sem × ✅ com, erros comuns, as classes e um teste rápido.

## ▶️ Como rodar

Sem Maven nem Gradle. Precisa de um JDK (o CI usa o 25).

**IntelliJ:** abra a pasta, marque `src` como *Sources Root* e rode a classe.

**Terminal (Git Bash):**
```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out c05_strings.exemplos.ManipulandoString
```

Se os acentos saírem errados no terminal do Windows, rode com `java -Dstdout.encoding=UTF-8 -cp out ...`.

## ⏭️ Próximo passo

Generics, `Set`/`Map`, exceções, arquivos, interfaces, lambdas, JDBC e JPA estão em
[Curso-Java-COMPLETO](https://github.com/k3vinrich4rd/Curso-Java-COMPLETO-Programa-o-Orientada-a-Objetos-Projetos).

## Licença
[LICENSE](LICENSE)
