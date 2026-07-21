public class Sample10 {
    public static void main(String[] args) {
        int[] arr = {1, 0, 1, 0, 0, 1, 1};
        int[] result = new int[arr.length];
        int j = 0;

        // First add evens
        for (int num : arr) {
            if (num % 2 == 0) {
                result[j++] = num;
            }
        }
        // Then add odds
        for (int num : arr) {
            if (num % 2 != 0) {
                result[j++] = num;
            }
        }

        System.out.print("Result array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
