import java.util.Scanner;

class Book {
    private int bookId;
    private String title;
    private String author;
    private double price;
    private static int totalBooks = 0;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    public void display() {
        System.out.printf("ID: %d | Title: %s | Author: %s | Price: Rs. %.2f%n",
                bookId, title, author, price);
    }

    // Overloaded search by Book ID
    public boolean search(int id) {
        return this.bookId == id;
    }

    // Overloaded search by Title
    public boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }

    // Returns the costlier book between this and another Book
    public Book getCostlierBook(Book other) {
        return (this.price >= other.price) ? this : other;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}

public class Q02_BookDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book[] books = {
            new Book(101, "Effective Java", "Joshua Bloch", 650.00),
            new Book(102, "Clean Code", "Robert C. Martin", 799.50),
            new Book(103, "Head First Java", "Kathy Sierra", 540.00)
        };

        System.out.println("Total Books Created: " + Book.getTotalBooks());
        System.out.println("\n--- Book Catalog ---");
        for (Book b : books) {
            b.display();
        }

        System.out.print("\nEnter Book ID to search: ");
        int searchId = Integer.parseInt(sc.nextLine().trim());
        boolean foundId = false;
        for (Book b : books) {
            if (b.search(searchId)) {
                System.out.print("Found by ID -> ");
                b.display();
                foundId = true;
                break;
            }
        }
        if (!foundId) {
            System.out.println("Book with ID " + searchId + " not found.");
        }

        System.out.print("\nEnter Book Title to search: ");
        String searchTitle = sc.nextLine().trim();
        boolean foundTitle = false;
        for (Book b : books) {
            if (b.search(searchTitle)) {
                System.out.print("Found by Title -> ");
                b.display();
                foundTitle = true;
                break;
            }
        }
        if (!foundTitle) {
            System.out.println("Book with Title \"" + searchTitle + "\" not found.");
        }

        Book costliest = books[0];
        for (int i = 1; i < books.length; i++) {
            costliest = costliest.getCostlierBook(books[i]);
        }
        System.out.print("\nCostliest Book -> ");
        costliest.display();

        sc.close();
    }
}
