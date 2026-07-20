class Assignment4 {
    public static void main(String[] args) {
        // Parse command line arguments
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        int sum = num1 + num2;

        // Print result in required format
        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum);
    }
}
