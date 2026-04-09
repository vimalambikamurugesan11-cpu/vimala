class Book { 
protected String title; 
protected String author; 
protected double price; 
 
// Constructor for Book class 
public Book(String title, String author, double price) 
{ 
this.title = title; 
this.author = author; 
this.price = price; 
} 
 
// Method to display book details 
public void displayDetails() 
{ 
System.out.println("Title: " + title); 
System.out.println("Author: " + author); 
System.out.println("Price: $" + price); 
} 
} 
 
// Derived class: EBook 
class EBook extends Book { 
private double fileSize; // in MB 
private String format; // e.g., PDF, EPUB 
 
// Constructor for EBook class 
public EBook(String title, String author, double price, double fileSize, String format) { 
super(title, author, price); // Call the constructor of the base class (Book) 
this.fileSize = fileSize; 
this.format = format; 
} 
 
public void displayDetails() 
{ 
super.displayDetails(); // Call the base class method 
System.out.println("File Size: " + fileSize + "MB"); 
 
System.out.println("Format: " + format); 
} 
} 
 
public class BookManagement 
{ 
public static void main(String[] args) 
{ 
// Creating an EBook object 
EBook eb = new EBook("Effective Java", "Joshua Bloch", 29.99, 4.5, "PDF"); 
 
 
// Displaying the details of both books 
System.out.println("EBook Details:"); 
eb.displayDetails(); 
 
} 
}