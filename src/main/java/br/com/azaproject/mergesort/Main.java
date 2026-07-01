package br.com.azaproject.mergesort;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] tamanhos = {100_000, 500_000, 1_000_000, 5_000_000};
        int repeticoes = 3;
        int quantidadeThreads = Runtime.getRuntime().availableProcessors();

        if (args.length > 0) {
            try {
                quantidadeThreads = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Argumento invalido para quantidade de threads. Usando valor padrao.");
            }
        }

        System.out.println("==============================================");
        System.out.println(" Trabalho Pratico Final - Merge Sort Paralelo ");
        System.out.println("==============================================");
        System.out.println("Processadores disponiveis: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Threads utilizadas: " + quantidadeThreads);
        System.out.println("Repeticoes por teste: " + repeticoes);
        System.out.println();

        for (int tamanho : tamanhos) {
            executarTeste(tamanho, repeticoes, quantidadeThreads);
        }
    }

    private static void executarTeste(int tamanho, int repeticoes, int quantidadeThreads) {
        long somaSequencial = 0;
        long somaParalelo = 0;

        System.out.println("----------------------------------------------");
        System.out.println("Tamanho do vetor: " + tamanho);

        for (int i = 1; i <= repeticoes; i++) {
            int[] vetorOriginal = GeradorVetor.gerarVetorAleatorio(tamanho, 1_000_000);
            int[] vetorSequencial = Arrays.copyOf(vetorOriginal, vetorOriginal.length);
            int[] vetorParalelo = Arrays.copyOf(vetorOriginal, vetorOriginal.length);

            long inicioSequencial = System.nanoTime();
            MergeSortSequencial.ordenar(vetorSequencial);
            long fimSequencial = System.nanoTime();

            long inicioParalelo = System.nanoTime();
            MergeSortParalelo.ordenar(vetorParalelo, quantidadeThreads);
            long fimParalelo = System.nanoTime();

            long tempoSequencial = fimSequencial - inicioSequencial;
            long tempoParalelo = fimParalelo - inicioParalelo;

            somaSequencial += tempoSequencial;
            somaParalelo += tempoParalelo;

            boolean sequencialOk = VerificadorOrdenacao.estaOrdenado(vetorSequencial);
            boolean paraleloOk = VerificadorOrdenacao.estaOrdenado(vetorParalelo);
            boolean resultadosIguais = Arrays.equals(vetorSequencial, vetorParalelo);

            System.out.printf("Repeticao %d:%n", i);
            System.out.printf("  Sequencial: %.4f s%n", tempoSequencial / 1_000_000_000.0);
            System.out.printf("  Paralelo:   %.4f s%n", tempoParalelo / 1_000_000_000.0);
            System.out.println("  Correto:    " + (sequencialOk && paraleloOk && resultadosIguais));
        }

        double mediaSequencial = somaSequencial / (double) repeticoes;
        double mediaParalelo = somaParalelo / (double) repeticoes;
        double speedup = mediaSequencial / mediaParalelo;
        double eficiencia = speedup / quantidadeThreads;

        System.out.println();
        System.out.printf("Media sequencial: %.4f s%n", mediaSequencial / 1_000_000_000.0);
        System.out.printf("Media paralela:   %.4f s%n", mediaParalelo / 1_000_000_000.0);
        System.out.printf("Speed-up:         %.2fx%n", speedup);
        System.out.printf("Eficiencia:       %.2f%%%n", eficiencia * 100);
        System.out.println();
    }
}
