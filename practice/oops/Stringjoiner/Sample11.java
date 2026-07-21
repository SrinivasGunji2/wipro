import java.util.ArrayList;
import java.util.StringJoiner;

public class Sample11 {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Srinivas");
        names.add("Ravi");
        names.add("Kiran");

        StringJoiner sj = new StringJoiner(",", "{", "}");
        for (String name : names) {
            sj.add(name);
        }

        System.out.println(sj.toString());
    }
}

