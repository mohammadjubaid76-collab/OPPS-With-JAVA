// Demonstrate both a default constructor and a parameterized constructor in a Book class.

class Book {
    String title;
    String author;

    Book() {
        title = "Unknown";
        author = "Unknown";
    }

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println("Title: " + title + ", Author: " + author);
    }
}

public class Constructors {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book("Wings of Fire", "A. P. J. Abdul Kalam");

        b1.display();
        b2.display();
    }
}