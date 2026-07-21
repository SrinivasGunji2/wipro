

public class Sample2 {
    public static void main(String[] args) {
        // Example inputs
        int a = 27;
        int b = 57;

        // Find last digits using modulus operator
        int lastA = a % 10;
        int lastB = b % 10;

        if (lastA == lastB) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}


