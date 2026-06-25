package SelectionSortSample;
import java.util.Arrays;
public class SortUsandoLibs {
    public static void main(String[] args) {
        int[] numbers = {1,90,37,40,98,22};
        System.out.println("Array original:");
        System.out.println(Arrays.toString(numbers));
        Arrays.sort(numbers); 
        System.out.println("Array ordenado:");
        System.out.println(Arrays.toString(numbers));      
    }
}