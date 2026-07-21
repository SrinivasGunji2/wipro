public class Sample2 {
    public static void main(String[] args) {
        String s1 = "Sachin";
        String s2 = "Tendulkar";

        String result = s1.toLowerCase() + " " + s2.toLowerCase();

        // Remove double-char if present
        result = result.replaceAll("(.)\\1", "$1");

        System.out.println("Result: " + result);
    }
}

