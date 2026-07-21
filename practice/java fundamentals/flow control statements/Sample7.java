

public class Sample7 {
     public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No values");
            return;
        }

        char ch = args[0].charAt(0);

        if (Character.isLowerCase(ch)) {
            System.out.println(Character.toUpperCase(ch));
        } else if (Character.isUpperCase(ch)) {
            System.out.println(Character.toLowerCase(ch));
        } else {
            System.out.println("Not an alphabet");
        }
    }
}
