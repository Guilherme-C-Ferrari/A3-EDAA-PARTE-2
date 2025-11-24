package Insertion_Sort;

public class Main {
    static void main() {
        int[] vetor_inicial = {8, 3, 5, 1, 9, 2, 4, 7, 6, 0};

        System.out.println("Vetor Original: ");
        imprimirVetor(vetor_inicial); // Imprime o vetor antes da ordenação

        insertionSort(vetor_inicial);

        System.out.println("\n--- Ordenando com Insertion Sort ---");

        System.out.println("Vetor Ordenado: ");
        imprimirVetor(vetor_inicial); // Imprime o vetor após a ordenação
    }

    public static void insertionSort(int[] vetor) {
        int n = vetor.length;

        for (int i = 1; i < n; i++) {
            int chave = vetor[i];
            int j = i - 1;

            while (j >= 0 && vetor[j] > chave) {
                vetor[j + 1] = vetor[j];
                j = j - 1;
            }
            vetor[j + 1] = chave;
        }
    }

    public static void imprimirVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + (i < vetor.length - 1 ? ", " : ""));
        }
        System.out.println();
    }
}