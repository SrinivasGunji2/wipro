public class Sample5 {
    public static void main(String[] args) {
        int[] arr = {12, 45, 2, 67, 34, 89, 1};

        // Initialize variables
        int largest1 = Integer.MIN_VALUE, largest2 = Integer.MIN_VALUE;
        int smallest1 = Integer.MAX_VALUE, smallest2 = Integer.MAX_VALUE;

        for (int num : arr) {
            // Check for largest
            if (num > largest1) {
                largest2 = largest1;
                largest1 = num;
            } else if (num > largest2) {
                largest2 = num;
            }

            // Check for smallest
            if (num < smallest1) {
                smallest2 = smallest1;
                smallest1 = num;
            } else if (num < smallest2) {
                smallest2 = num;
            }
        }

        System.out.println("Largest two numbers: " + largest1 + ", " + largest2);
        System.out.println("Smallest two numbers: " + smallest1 + ", " + smallest2);
    }
}
