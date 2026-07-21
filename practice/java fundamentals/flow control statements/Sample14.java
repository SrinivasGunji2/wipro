public class Sample14 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No values");
            return;
        }

        int num = Integer.parseInt(args[0]);
        int sum = 0;

        for (int temp = num; temp > 0; temp = temp / 10) {
            int digit = temp % 10;   // extract last digit
            sum = sum + digit;       // add to sum
        }

        System.out.println("Sum of digits = " + sum);
    }
}
