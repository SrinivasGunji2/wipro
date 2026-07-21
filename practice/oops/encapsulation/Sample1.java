class Author {
    private String name;
    private String email;
    private char gender;

    // Parameterized constructor
    Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public char getGender() { return gender; }

    // toString for easy printing
    public String toString() {
        return "Author[name=" + name + ", email=" + email + ", gender=" + gender + "]";
    }
}

class Book {
    private String name;
    private Author author;   // HAS-A relationship
    private double price;
    private int qtyInStock;

    // Parameterized constructor
    Book(String name, Author author, double price, int qtyInStock) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qtyInStock = qtyInStock;
    }

    // Getters and Setters
    public String getName() { return name; }
    public Author getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getQtyInStock() { return qtyInStock; }

    public void setPrice(double price) { this.price = price; }
    public void setQtyInStock(int qtyInStock) { this.qtyInStock = qtyInStock; }

    // toString for easy printing
    public String toString() {
        return "Book[name=" + name + ", " + author.toString() +
               ", price=" + price + ", qtyInStock=" + qtyInStock + "]";
    }
}

public class Sample1 {
    public static void main(String[] args) {
        Author a = new Author("Srinivas", "srinivas@example.com", 'M');
        Book b = new Book("Java Fundamentals", a, 499.99, 10);

        System.out.println(b.toString());
    }
}
