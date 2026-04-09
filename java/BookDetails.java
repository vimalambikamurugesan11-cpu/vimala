class Book {
    int id;
    String title;
    String author;
    double price;

    // Default Constructor
    Book() {
        id = 0;
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized Constructor
    Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Copy Constructor
    Book(Book b) {
        this.id = b.id;
        this.title = b.title;
        this.author = b.author;
        this.price = b.price;
    }

    // Method to display book details
    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("------------------------");
    }

    public static void main(String[] args) {
        // Using default constructor
        Book b1 = new Book();
        b1.display();

        // Using parameterized constructor
        Book b2 = new Book(101, "Java Basics", "James Gosling", 499.99);
        b2.display();

        // Using copy constructor
        Book b3 = new Book(b2);
        b3.display();
    }
}