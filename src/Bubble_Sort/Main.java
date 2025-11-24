package Bubble_Sort;

public class Main {
    static void main() {
        int[] vetor_inicial = {8, 3, 5, 1, 9, 2, 4, 7, 6, 0};

        System.out.println("Vetor Original: ");
        imprimirVetor(vetor_inicial); // Imprime o vetor antes da ordenação

        bubbleSort(vetor_inicial);

        System.out.println("\n--- Ordenando com Bubble Sort ---");

        System.out.println("Vetor Ordenado: ");
        imprimirVetor(vetor_inicial); // Imprime o vetor após a ordenação
    }

    public static void bubbleSort(int[] vetor) {
        int n = vetor.length;
        boolean trocou;

        for (int i = 0; i < n - 1; i++) {
            trocou = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocou = true;
                }
            }

            if (!trocou) {
                break;
            }
        }
    }

    public static void imprimirVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + (i < vetor.length - 1 ? ", " : ""));
        }
        System.out.println();
    }
}