package Selection_Sort;

public class Main {
    static void main() {
        int[] vetor_inicial = {8, 3, 5, 1, 9, 2, 4, 7, 6, 0};

        System.out.println("Vetor Original: ");
        imprimirVetor(vetor_inicial); // Imprime o vetor antes da ordenação

        selectionSort(vetor_inicial);

        System.out.println("\n--- Ordenando com Selection Sort ---");

        System.out.println("Vetor Ordenado: ");
        imprimirVetor(vetor_inicial); // Imprime o vetor após a ordenação
    }

    public static void selectionSort(int[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n - 1; i++) {
            int indice_minimo = i;

            for (int j = i + 1; j < n; j++) {
                if (vetor[j] < vetor[indice_minimo]) {
                    indice_minimo = j;
                }
            }

            if (indice_minimo != i) {
                int temp = vetor[i];
                vetor[i] = vetor[indice_minimo];
                vetor[indice_minimo] = temp;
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