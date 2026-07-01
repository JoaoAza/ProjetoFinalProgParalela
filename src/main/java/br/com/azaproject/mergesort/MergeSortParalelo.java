package br.com.azaproject.mergesort;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class MergeSortParalelo {
    private static final int LIMITE_SEQUENCIAL = 20_000;

    public static void ordenar(int[] vetor, int quantidadeThreads) {
        if (vetor == null || vetor.length <= 1) {
            return;
        }

        if (quantidadeThreads <= 0) {
            quantidadeThreads = Runtime.getRuntime().availableProcessors();
        }

        int[] auxiliar = new int[vetor.length];
        ForkJoinPool pool = new ForkJoinPool(quantidadeThreads);

        try {
            pool.invoke(new TarefaMergeSort(vetor, auxiliar, 0, vetor.length - 1));
        } finally {
            pool.shutdown();
        }
    }

    private static class TarefaMergeSort extends RecursiveAction {
        private final int[] vetor;
        private final int[] auxiliar;
        private final int inicio;
        private final int fim;

        public TarefaMergeSort(int[] vetor, int[] auxiliar, int inicio, int fim) {
            this.vetor = vetor;
            this.auxiliar = auxiliar;
            this.inicio = inicio;
            this.fim = fim;
        }

        @Override
        protected void compute() {
            if (inicio >= fim) {
                return;
            }

            if (fim - inicio + 1 <= LIMITE_SEQUENCIAL) {
                mergeSortSequencialLocal(vetor, auxiliar, inicio, fim);
                return;
            }

            int meio = inicio + (fim - inicio) / 2;

            TarefaMergeSort esquerda = new TarefaMergeSort(vetor, auxiliar, inicio, meio);
            TarefaMergeSort direita = new TarefaMergeSort(vetor, auxiliar, meio + 1, fim);

            invokeAll(esquerda, direita);
            MergeSortSequencial.intercalar(vetor, auxiliar, inicio, meio, fim);
        }
    }

    private static void mergeSortSequencialLocal(int[] vetor, int[] auxiliar, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        int meio = inicio + (fim - inicio) / 2;
        mergeSortSequencialLocal(vetor, auxiliar, inicio, meio);
        mergeSortSequencialLocal(vetor, auxiliar, meio + 1, fim);
        MergeSortSequencial.intercalar(vetor, auxiliar, inicio, meio, fim);
    }
}
