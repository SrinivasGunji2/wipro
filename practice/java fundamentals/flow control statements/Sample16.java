public class Sample16 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No values");
            return;
        }

        int num = Integer.parseInt(args[0]);
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;          // extract last digit
            reversed = reversed * 10 + digit; // build reversed number
            num = num / 10;                // remove last digit
        }

        System.out.println("Reversed number = " + reversed);
    }
}

