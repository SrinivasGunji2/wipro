import java.util.Arrays;

public class Sample6 {
    public static void main(String[] args) {
        int[] arr = {12, 45, 2, 67, 34, 89, 1};

        // Sort the array
        Arrays.sort(arr);

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
