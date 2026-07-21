public class Sample12 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No values");
            return;
        }

        int num = Integer.parseInt(args[0]);
        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false; // 0 and 1 are not prime
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " is a Prime number");
        } else {
            System.out.println(num + " is Not a Prime number");
        }
    }
}
