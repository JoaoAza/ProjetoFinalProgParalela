package br.com.azaproject.mergesort;

import java.util.Random;

public class GeradorVetor {
    public static int[] gerarVetorAleatorio(int tamanho, int valorMaximo) {
        Random random = new Random();
        int[] vetor = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            vetor[i] = random.nextInt(valorMaximo);
        }

        return vetor;
    }
}
