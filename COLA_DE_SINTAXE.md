# Cola de sintaxe — Java básico

[← índice](README.md)

## Esqueleto
```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Olá");
    }
}
```

## Tipos
```java
int i = 10;            long l = 10L;
double d = 2.5;        boolean ok = true;
char c = 'a';           String s = "texto";
var auto = 10;         // o compilador deduz o tipo
final double PI = 3.14159;   // constante
int cortado = (int) 2.9;     // 2 (cast corta, não arredonda)
```

## Entrada e saída
[capítulo →](src/c01_entrada_e_saida/README.md)
```java
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();          double d = sc.nextDouble();
char c = sc.next().charAt(0);
sc.nextLine();                 // limpa o Enter antes de ler uma linha
String linha = sc.nextLine();
System.out.printf("%d %.2f %c %s%n", n, d, c, linha);
```

## Operadores e Math
[capítulo →](src/c02_operadores/README.md)
```java
int a = 7, b = 2;
int q = a / b, r = a % b;              // 3 e 1
double exata = (double) a / b;         // 3.5
boolean faixa = a >= 0 && a <= 10;     // && || !
double raiz = Math.sqrt(9), pot = Math.pow(2, 3), abs = Math.abs(-4);
```

## Condicionais
[capítulo →](src/c03_condicionais/README.md)
```java
int x = 5;
if (x > 0) {
    System.out.println("positivo");
} else if (x < 0) {
    System.out.println("negativo");
} else {
    System.out.println("zero");
}
String par = x % 2 == 0 ? "par" : "ímpar";
String dia = switch (x) {
    case 1 -> "domingo";
    case 2 -> "segunda";
    default -> "outro";
};
```

## Repetição
[capítulo →](src/c04_repeticao/README.md)
```java
for (int i = 0; i < 10; i++) { }
int n = 3;
while (n > 0) { n--; }
do { n++; } while (n < 3);
int[] v = {1, 2, 3};
for (int item : v) { }
// break sai do laço; continue pula para a próxima volta
```

## Strings
[capítulo →](src/c05_strings/README.md)
```java
String s = " Java ";
s.length(); s.trim(); s.toUpperCase(); s.toLowerCase();
s.substring(1, 3); s.charAt(0); s.indexOf("a"); s.contains("av");
s.equals("Java"); s.equalsIgnoreCase("java");   // nunca ==
s.replace("a", "o"); s.split(" ");
int num = Integer.parseInt("42");
```

## Funções
[capítulo →](src/c06_funcoes/README.md)
```java
static int dobro(int n) {
    return n * 2;
}

static void mostrar(String msg) {
    System.out.println(msg);
}
```

## Classe
[capítulo →](src/c07_poo/README.md)
```java
public class Pessoa {
    private static int total = 0;
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
        total++;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public static int getTotal() { return total; }

    @Override
    public String toString() { return nome; }
}
```

## Vetor
[capítulo →](src/c08_vetores/README.md)
```java
int[] v = new int[5];              // tudo 0
String[] nomes = {"Ana", "Bia"};
for (int i = 0; i < v.length; i++) v[i] = i;
System.out.println(Arrays.toString(v));   // java.util.Arrays
```

## Lista
[capítulo →](src/c09_listas/README.md)
```java
List<String> l = new ArrayList<>();
l.add("Ana"); l.add(0, "Bia");
l.get(0); l.set(0, "Caio"); l.size(); l.contains("Ana"); l.indexOf("Ana");
l.remove("Ana"); l.removeIf(x -> x.startsWith("C"));
List<String> comB = l.stream().filter(x -> x.startsWith("B")).toList();
```

## Matriz
[capítulo →](src/c10_matrizes/README.md)
```java
int[][] m = new int[3][4];
for (int i = 0; i < m.length; i++)
    for (int j = 0; j < m[i].length; j++)
        m[i][j] = i * j;
```

## Data e hora
[capítulo →](src/c11_data_e_hora/README.md)
```java
LocalDate hoje = LocalDate.now();
DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
LocalDateTime dt = LocalDateTime.parse("20/11/2022 01:30", br);
String texto = dt.format(br);
LocalDate depois = hoje.plusDays(7);                  // objeto novo
long dias = ChronoUnit.DAYS.between(hoje, depois);
```

## Enum e composição
[capítulo →](src/c12_enum_e_composicao/README.md)
```java
enum Nivel { JUNIOR, PLENO, SENIOR }

class Time {
    private final List<String> pessoas = new ArrayList<>();   // tem vários
    private Nivel nivel = Nivel.valueOf("JUNIOR");             // tem um
    public void adicionar(String p) { pessoas.add(p); }
}
```

## Erros em tempo de execução
[capítulo →](src/c01_entrada_e_saida/README.md)
```java
try {
    int n = Integer.parseInt("abc");
} catch (NumberFormatException e) {
    System.out.println("Número inválido: " + e.getMessage());
}
```

## Exercícios
Pratique em [13 · Exercícios básicos](src/c13_exercicios_basicos/README.md).
