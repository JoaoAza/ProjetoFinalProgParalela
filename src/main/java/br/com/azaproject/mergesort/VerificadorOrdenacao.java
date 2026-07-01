package br.com.azaproject.mergesort;

public class VerificadorOrdenacao {
    public static boolean estaOrdenado(int[] vetor) {
        if (vetor == null || vetor.length <= 1) {
            return true;
        }

        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i - 1] > vetor[i]) {
                return false;
            }
        }

        return true;
    }
}
