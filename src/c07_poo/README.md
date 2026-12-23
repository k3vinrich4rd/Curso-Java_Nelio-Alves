# 07 · Orientação a objetos

[← Funções](../c06_funcoes/README.md) · [índice](../../README.md) · [Vetores →](../c08_vetores/README.md)

## 🎯 Em 30 segundos
Classe é o molde; objeto é o que sai do molde com `new`. Ela junta **dados** (atributos) e **comportamento** (métodos). **Analogia:** a planta de uma casa e as casas construídas: mesma planta, moradores diferentes.

```mermaid
flowchart LR
  x["x"] --> OX["Triangle: a=3 b=4 c=5"]
  y["y"] --> OY["Triangle: a=7 b=8 c=9"]
  z["z = x"] --> OX
```
Atribuir um objeto a outra variável copia a **referência**, não o objeto.

## ✍️ Sintaxe para copiar
```java
public class Produto {
    private static final double TAXA = 0.06;   // static: um só para a classe; final: constante
    private String nome;                       // private: só a classe mexe
    private double preco;

    public Produto(String nome, double preco) { // construtor: roda no new
        this.nome = nome;                       // this.nome é o atributo
        this.preco = preco;
    }

    public Produto(String nome) {              // sobrecarga: outros parâmetros
        this(nome, 0.0);                       // reaproveita o construtor acima
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double precoComTaxa() { return preco * (1 + TAXA); }

    @Override
    public String toString() {                 // usado ao imprimir o objeto
        return nome + " - " + String.format("%.2f", preco);
    }
}
```

## ❌ Sem × ✅ Com
```java
// ❌ atributo público: qualquer um põe saldo negativo
class Conta { public double saldo; }
```
```java
// ✅ a regra mora na classe
class Conta {
    private double saldo;
    public void depositar(double v) {
        if (v > 0) saldo += v;
    }
    public double getSaldo() { return saldo; }
}
```

## ⚠️ Erros comuns
- **`NullPointerException`**: usar objeto declarado e não criado.
- **`name = name;`** sem `this`: o atributo continua vazio.
- **Chamar método de instância direto do `main`**: é preciso um objeto (`new`).
- **Depois de criar um construtor com parâmetros**, o construtor vazio deixa de existir sozinho.
- **`static` em dado que é de cada objeto**: todos passam a compartilhar o mesmo valor.

## 🗂️ Ordem de leitura
[`introducao`](introducao) → [`exercicios`](exercicios) → [`construtores`](construtores) → [`sobrecarga`](sobrecarga) → [`encapsulamento`](encapsulamento) → [`membros_estaticos`](membros_estaticos) (três versões da mesma calculadora)

## 📂 Classes

**Introdução**

| Classe | O que mostra |
|---|---|
| [ResolvendoUmProblemaSemPoo](introducao/ResolvendoUmProblemaSemPoo.java) | Área de dois triângulos SEM orientação a objetos. |

**Introdução › produto**

| Classe | O que mostra |
|---|---|
| [Main](introducao/produto/Main.java) | Usar o Product: preencher atributos, somar e retirar do estoque. |
| [Product](introducao/produto/Product.java) | Classe com atributos, métodos que mudam o estado e toString. |

**Introdução › triangulo**

| Classe | O que mostra |
|---|---|
| [Main](introducao/triangulo/Main.java) | Criar objetos com new e chamar métodos. |
| [Triangle](introducao/triangulo/Triangle.java) | Primeira classe: agrupa dados (a, b, c) e comportamento (area). |

**Exercícios › aluno**

| Classe | O que mostra |
|---|---|
| [Main](exercicios/aluno/Main.java) | aprovado ou reprovado (mínimo 60). |
| [Student](exercicios/aluno/Student.java) | métodos que decidem com base nos atributos (nota final e pontos que faltam). |

**Exercícios › conta**

| Classe | O que mostra |
|---|---|
| [Account](exercicios/conta/Account.java) | encapsulamento: saldo só muda por depósito e saque (taxa de 5,00). |
| [Main](exercicios/conta/Main.java) | escolher o construtor conforme exista depósito inicial. |

**Exercícios › funcionario**

| Classe | O que mostra |
|---|---|
| [Employee](exercicios/funcionario/Employee.java) | salário líquido e aumento por porcentagem sobre o bruto. |
| [Main](exercicios/funcionario/Main.java) | ler o funcionário, mostrar, aumentar e mostrar de novo. |

**Exercícios › retangulo**

| Classe | O que mostra |
|---|---|
| [Main](exercicios/retangulo/Main.java) | ler largura e altura e imprimir o objeto. |
| [Rectangle](exercicios/retangulo/Rectangle.java) | métodos que calculam a partir dos atributos (área, perímetro, diagonal) e toString. |

**Construtores**

| Classe | O que mostra |
|---|---|
| [Exemplo1Product](construtores/Exemplo1Product.java) | Construtor: método especial que roda no new. |
| [Main](construtores/Main.java) | Criar um produto passando os dados para o construtor. |

**Sobrecarga**

| Classe | O que mostra |
|---|---|
| [Exemplo3Product](sobrecarga/Exemplo3Product.java) | Sobrecarga de construtores + encapsulamento (private, get e set). |
| [Main](sobrecarga/Main.java) | Usar o construtor de dois parâmetros. |

**Encapsulamento**

| Classe | O que mostra |
|---|---|
| [Exemplo3Product](encapsulamento/Exemplo3Product.java) | Versão com atributos public, sem get/set (o "antes" do encapsulamento). |
| [Main](encapsulamento/Main.java) | Ler e alterar atributos private por get e set. |

**Membros estáticos › Primeira versão**

| Classe | O que mostra |
|---|---|
| [PrimeiraVersao](membros_estaticos/primeira_versao/PrimeiraVersao.java) | static: métodos e constante na própria classe do main. |

**Membros estáticos › Segunda versão**

| Classe | O que mostra |
|---|---|
| [SegundaVersao](membros_estaticos/segunda_versao/SegundaVersao.java) | Mesma conta usando um objeto Calculator (métodos de instância). |

**Membros estáticos › Segunda versão › util**

| Classe | O que mostra |
|---|---|
| [Calculator](membros_estaticos/segunda_versao/util/Calculator.java) | Calculadora com métodos de instância. |

**Membros estáticos › Terceira versão**

| Classe | O que mostra |
|---|---|
| [TerceiraVersao](membros_estaticos/terceira_versao/TerceiraVersao.java) | Chamar métodos static pelo nome da classe. |

**Membros estáticos › Terceira versão › util**

| Classe | O que mostra |
|---|---|
| [Calculator2](membros_estaticos/terceira_versao/util/Calculator2.java) | Classe utilitária: tudo static. |

**Membros estáticos › conversor de moeda**

| Classe | O que mostra |
|---|---|
| [CurrencyConverter](membros_estaticos/conversor_de_moeda/CurrencyConverter.java) | Conversor de dólar para real com atributos e método static (com 6% de imposto). |
| [Main](membros_estaticos/conversor_de_moeda/Main.java) | Usar membros static sem criar objeto. |

## 🧠 Teste rápido
Dada `class P { int q; }`:

**1.** `P a = new P(); P b = a; b.q = 5;` — quanto vale `a.q`?
A) `0` · B) `5` · C) `null` · D) erro
<details><summary>Resposta</summary>

**B.** `a` e `b` apontam para o mesmo objeto.
</details>

**2.** Logo após `new P()`, `q` vale:
A) lixo de memória · B) `null` · C) `0` · D) não compila
<details><summary>Resposta</summary>

**C.** Atributos recebem valor padrão: `0`, `false` ou `null`.
</details>

**3.** Um método `static` pode usar um atributo de instância direto pelo nome?
A) sim · B) não, precisa de um objeto · C) só se for `public` · D) só no `main`
<details><summary>Resposta</summary>

**B.** `static` pertence à classe; não há um `this`.
</details>

---
[← Funções](../c06_funcoes/README.md) · [índice](../../README.md) · [Vetores →](../c08_vetores/README.md)
