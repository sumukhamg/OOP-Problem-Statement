package LibrarySimulationSystem;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Book1", "author1");
        Book b2 = new Book("Book2", "author2");
        Book b3 = new Book("Book3", "author3");
        Book b4 = new Book("Book4", "author4");
        Book b5 = new Book("Book5", "author5");

        Book[] books = new Book[5];

        books[0] = b1;
        books[1] = b2;
        books[2] = b3;
        books[3] = b4;
        books[4] = b5;

        b1.issue();
        b1.returnBook();

        b2.returnBook();
    }
}
