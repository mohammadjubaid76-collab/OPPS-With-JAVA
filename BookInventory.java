public class BookInventory {
  String title;
  String author;
  double price;

  // Implement Multiple constructor
  public BookInventory() {
    this.title = "unknown";
    this.author = "Unknown";
    this.price = 2000;

  }

  public BookInventory(String title, String author) {
    this.title = "unknown";
    this.author = "Kartik";

  }

  public BookInventory(String title, String author, double price) {
    this.title = "unknown";
    this.author = "Unknown";
    this.price = 2000;

  }

  void display() {
    System.out.println("Enter the title" + title);
    System.out.println("Enter the author" + author);
    System.out.println("enter the price" + price);
  }

  public static void main(String[] args) {
    BookInventory b1 = new BookInventory();
    b1.display();

  }

}