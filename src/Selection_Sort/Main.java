package Selection_Sort;

public class Main {
    static void main() {
        int[] vetorInicial = {8, 3, 5, 1, 9, 2, 4, 7, 6, 0};

        System.out.println("Vetor Original: ");
        imprimirVetor(vetorInicial); // Imprime o vetor antes da ordenação

        selectionSort(vetorInicial);

        System.out.println("\n--- Ordenando com Selection Sort ---");

        System.out.println("Vetor Ordenado: ");
        imprimirVetor(vetorInicial); // Imprime o vetor após a ordenação
    }

    public static void selectionSort(int[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;

            for (int j = i + 1; j < n; j++) {
                if (vetor[j] < vetor[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }

            if (indiceMinimo != i) {
                int temp = vetor[i];
                vetor[i] = vetor[indiceMinimo];
                vetor[indiceMinimo] = temp;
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