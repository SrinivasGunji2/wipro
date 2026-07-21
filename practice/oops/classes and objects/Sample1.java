class Box {
    int width, height, depth;

    // Parameterized constructor
    Box(int w, int h, int d) {
        width = w;
        height = h;
        depth = d;
    }

    // Method to calculate volume
    int volume() {
        return width * height * depth;
    }
}

public class Sample1 {
    public static void main(String[] args) {
        Box b = new Box(10, 20, 30);
        System.out.println("Volume of Box = " + b.volume());
    }
}
