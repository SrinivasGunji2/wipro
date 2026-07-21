class Fruit {
    String name;
    String taste;
    String size;

    Fruit(String name, String taste, String size) {
        this.name = name;
        this.taste = taste;
        this.size = size;
    }

    public void eat() {
        System.out.println(name + " tastes " + taste);
    }
}

class Apple extends Fruit {
    Apple(String size) {
        super("Apple", "sweet", size);
    }

    @Override
    public void eat() {
        System.out.println("Apple tastes sweet and juicy");
    }
}

class Orange extends Fruit {
    Orange(String size) {
        super("Orange", "sour", size);
    }

    @Override
    public void eat() {
        System.out.println("Orange tastes tangy and citrusy");
    }
}

public class Sample1 {
    public static void main(String[] args) {
        Fruit f = new Fruit("Generic Fruit", "neutral", "medium");
        f.eat();

        Apple a = new Apple("small");
        a.eat();

        Orange o = new Orange("large");
        o.eat();
    }
}
