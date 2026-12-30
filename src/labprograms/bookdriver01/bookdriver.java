
package labprograms.bookdriver01;

class book {
    int bookId;
    String bookName;
    String author;
    double price;

    // Default constructor
    book() {
        bookId = 101;
        bookName = "unknown";
        author = "unknown";
        price = 0.0;
    }

    // Parameterized constructor (4 parameters)
    book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // Constructor with 2 parameters
    book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "not assigned";
        this.price = 0.0;
    }

    // Constructor with 3 parameters
    book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    // Display method
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------------");
    }
}

public class bookdriver {
    public static void main(String[] args) {

        book b1 = new book();

        book b2 = new book(102, "Java Programming",
                "James Gosling", 650.50);

        book b3 = new book(103, "Python Programming");

        book b4 = new book(104, "Effective Java",
                "Joshua Bloch");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
