# Ordenação Paralela com Merge Sort em Java

## 1. Introdução

Este projeto foi desenvolvido como Trabalho Prático Final da disciplina de Programação Paralela e Distribuída.

O objetivo é aplicar conceitos de programação paralela em um problema clássico da Ciência da Computação: a ordenação de dados. Para isso, foi escolhido o algoritmo Merge Sort, que utiliza a estratégia de divisão e conquista e pode ser adaptado para execução paralela.

O projeto compara duas versões do algoritmo:

1. Merge Sort sequencial.
2. Merge Sort paralelo utilizando múltiplas threads.

A comparação é feita com base no tempo de execução, speed-up e eficiência da versão paralela.

## 2. Objetivo

Implementar e analisar uma versão paralela do algoritmo Merge Sort em Java, comparando seu desempenho com uma versão sequencial.

Os principais objetivos são:

- Aplicar conceitos de multithreading.
- Dividir uma tarefa computacional em subtarefas menores.
- Avaliar o ganho de desempenho da execução paralela.
- Verificar a corretude dos resultados obtidos.
- Calcular speed-up e eficiência.

## 3. Fundamentação teórica

### 3.1 Merge Sort

Merge Sort é um algoritmo clássico de ordenação baseado na técnica de divisão e conquista.

A ideia principal é dividir o vetor em duas partes, ordenar cada parte separadamente e depois intercalar os resultados em um único vetor ordenado.

O funcionamento geral é:

1. Dividir o vetor em duas metades.
2. Ordenar recursivamente a metade esquerda.
3. Ordenar recursivamente a metade direita.
4. Intercalar as duas metades ordenadas.

A complexidade do Merge Sort é O(n log n), o que o torna mais eficiente que algoritmos simples como Bubble Sort, cuja complexidade é O(n²).

### 3.2 Programação paralela

Programação paralela consiste em dividir um problema em partes menores que podem ser executadas simultaneamente.

No caso do Merge Sort, a ordenação da metade esquerda e da metade direita do vetor pode ocorrer em paralelo, pois são operações independentes até o momento da intercalação.

### 3.3 Fork/Join Framework

A versão paralela foi implementada em Java usando o Fork/Join Framework.

Esse recurso permite dividir uma tarefa grande em tarefas menores, executá-las em paralelo e depois combinar os resultados.

No projeto, cada tarefa de ordenação pode criar duas novas subtarefas:

- Uma para ordenar a metade esquerda do vetor.
- Outra para ordenar a metade direita do vetor.

Após a conclusão das duas tarefas, as partes são intercaladas.

## 4. Como executar

### 4.1 Pré-requisitos

É necessário ter instalado:

- Java 17 ou superior.
- Maven.

Para verificar as versões:

```bash
java -version
mvn -version
```

### 4.2 Execução com Maven

Na pasta raiz do projeto, execute:

```bash
mvn compile exec:java
```

Também é possível informar a quantidade de threads desejada.

Exemplo usando 4 threads:

```bash
mvn compile exec:java -Dexec.args="4"
```

### 4.3 Execução manual sem Maven

Também é possível compilar manualmente:

```bash
javac -d out src/main/java/br/com/azaproject/mergesort/*.java
java -cp out br.com.azaproject.mergesort.Main
```

Com quantidade de threads definida:

```bash
java -cp out br.com.azaproject.mergesort.Main 4
```

## 5. Funcionamento do programa

O programa executa os seguintes passos:

1. Gera um vetor aleatório.
2. Cria duas cópias iguais do vetor.
3. Ordena uma cópia usando Merge Sort sequencial.
4. Ordena outra cópia usando Merge Sort paralelo.
5. Mede o tempo de execução das duas versões.
6. Verifica se os vetores foram ordenados corretamente.
7. Compara os resultados.
8. Calcula speed-up e eficiência.

## 6. Métricas utilizadas

### 6.1 Tempo de execução

O tempo de execução mede quanto tempo cada versão do algoritmo levou para ordenar o vetor.

### 6.2 Speed-up

O speed-up indica quantas vezes a versão paralela foi mais rápida que a versão sequencial.

A fórmula usada é:

```text
Speed-up = Tempo Sequencial / Tempo Paralelo
```

Exemplo:

```text
Tempo sequencial = 2,00 s
Tempo paralelo = 1,00 s
Speed-up = 2,00x
```

Nesse caso, a versão paralela foi duas vezes mais rápida.

### 6.3 Eficiência

A eficiência indica o aproveitamento das threads utilizadas.

A fórmula usada é:

```text
Eficiência = Speed-up / Número de threads
```

Exemplo:

```text
Speed-up = 2,00
Threads = 4
Eficiência = 0,50 = 50%
```

## 7. Observações sobre paralelismo

A versão paralela não cria threads infinitamente para todos os elementos do vetor. Isso seria ineficiente, pois o custo de criação e gerenciamento das tarefas poderia ser maior do que o ganho de desempenho.

Por isso, foi definido um limite chamado `LIMITE_SEQUENCIAL`. Quando o trecho do vetor fica pequeno o suficiente, a ordenação passa a ser feita de forma sequencial.

Essa estratégia reduz o overhead e melhora o desempenho geral.

## 8. Exemplo de saída

```text
==============================================
 Trabalho Pratico Final - Merge Sort Paralelo
==============================================
Processadores disponiveis: 8
Threads utilizadas: 8
Repeticoes por teste: 3

----------------------------------------------
Tamanho do vetor: 100000
Repeticao 1:
  Sequencial: 0.0210 s
  Paralelo:   0.0138 s
  Correto:    true

Media sequencial: 0.0221 s
Media paralela:   0.0142 s
Speed-up:         1.56x
Eficiencia:       19.50%
```

Os tempos podem variar de acordo com o computador utilizado, quantidade de núcleos do processador, memória disponível e outros processos em execução.

## 9. Conclusão

O projeto demonstrou a aplicação de programação paralela em um problema clássico de ordenação.

A versão paralela do Merge Sort divide o vetor em partes menores, permitindo que diferentes trechos sejam ordenados simultaneamente. Em vetores maiores, essa abordagem tende a apresentar melhor desempenho em comparação com a versão sequencial.

Entretanto, o ganho de desempenho não é sempre proporcional ao número de threads utilizadas, pois existem custos relacionados à criação de tarefas, sincronização, intercalação dos vetores e gerenciamento pelo sistema operacional.

Dessa forma, o trabalho mostra que o paralelismo pode melhorar o desempenho, mas também exige análise cuidadosa para evitar overhead excessivo.

## 10. Referências

- DEITEL, Paul; DEITEL, Harvey. Java: como programar. 8. ed. São Paulo: Pearson Prentice Hall, 2011.
- SILBERSCHATZ, Abraham; GALVIN, Peter; GAGNE, Greg. Sistemas Operacionais com Java. 7. ed. São Paulo: Elsevier, 2008.
- ORACLE. Fork/Join. Documentação oficial do Java.
- CORMEN, Thomas H.; LEISERSON, Charles E.; RIVEST, Ronald L.; STEIN, Clifford. Algoritmos: Teoria e Prática.
