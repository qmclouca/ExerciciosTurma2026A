package SelectionSortSample;
public class SelectionSortSample {
    public static void main(String[] args) {
        int[] numbers = {1,90,37,40,98,22};
        System.out.println("Array original:");
        mostrarArray(numbers);
        selectionSort(numbers);
        System.out.println("Array ordenado:");
        mostrarArray(numbers);        
    }

    public static void selectionSort(int[] array) {
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Troca o elemento mínimo encontrado com o primeiro elemento
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;

        }
    }

    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}