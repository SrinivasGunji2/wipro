class Calculator {
    // Static method for int power
    public static int powerInt(int num1, int num2) {
        return (int) Math.pow(num1, num2);
    }

    // Static method for double power
    public static double powerDouble(double num1, double num2) {
        return Math.pow(num1, num2);
    }
}

public class Sample2 {
    public static void main(String[] args) {
        System.out.println("powerInt(2,3) = " + Calculator.powerInt(2, 3));
        System.out.println("powerDouble(2.5,3.5) = " + Calculator.powerDouble(2.5, 3.5));
    }
}

