public class Sample9 {
    public static void main(String[] args) {
        int[] arr = {1, 10, 10, 2};
        int[] result = new int[arr.length];
        int j = 0;

        for (int num : arr) {
            if (num != 10) {
                result[j++] = num;
            }
        }

        // remaining positions are already 0
        System.out.print("Result array: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
