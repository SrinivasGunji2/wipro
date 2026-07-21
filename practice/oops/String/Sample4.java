public class Sample4 {
    public static void main(String[] args) {
        String str = "Wipro";

        if (str.length() % 2 == 0) {
            String half = str.substring(0, str.length() / 2);
            System.out.println("Half string: " + half);
        } else {
            System.out.println("null");
        }
    }
}

