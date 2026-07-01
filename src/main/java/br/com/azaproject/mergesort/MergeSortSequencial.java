package br.com.azaproject.mergesort;

public class MergeSortSequencial {
    public static void ordenar(int[] vetor) {
        if (vetor == null || vetor.length <= 1) {
            return;
        }

        int[] auxiliar = new int[vetor.length];
        mergeSort(vetor, auxiliar, 0, vetor.length - 1);
    }

    private static void mergeSort(int[] vetor, int[] auxiliar, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        int meio = inicio + (fim - inicio) / 2;

        mergeSort(vetor, auxiliar, inicio, meio);
        mergeSort(vetor, auxiliar, meio + 1, fim);
        intercalar(vetor, auxiliar, inicio, meio, fim);
    }

    public static void intercalar(int[] vetor, int[] auxiliar, int inicio, int meio, int fim) {
        for (int i = inicio; i <= fim; i++) {
            auxiliar[i] = vetor[i];
        }

        int esquerda = inicio;
        int direita = meio + 1;
        int atual = inicio;

        while (esquerda <= meio && direita <= fim) {
            if (auxiliar[esquerda] <= auxiliar[direita]) {
                vetor[atual] = auxiliar[esquerda];
                esquerda++;
            } else {
                vetor[atual] = auxiliar[direita];
                direita++;
            }
            atual++;
        }

        while (esquerda <= meio) {
            vetor[atual] = auxiliar[esquerda];
            esquerda++;
            atual++;
        }
    }
}
