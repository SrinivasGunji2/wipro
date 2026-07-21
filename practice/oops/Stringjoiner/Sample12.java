import java.util.StringJoiner;

public class Sample12 {
    public static void main(String[] args) {
        StringJoiner s1 = new StringJoiner("-");
        s1.add("Delhi").add("Mumbai").add("Chennai");

        StringJoiner s2 = new StringJoiner("-");
        s2.add("Hyderabad").add("Bangalore").add("Kolkata");

        // i) s1 merged to s2
        s1.merge(s2);
        System.out.println("s1 merged to s2: " + s1);

        // ii) s2 merged to s1
        s2.merge(s1);
        System.out.println("s2 merged to s1: " + s2);
    }
}

