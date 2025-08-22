package Task3;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book(1, "1984","George Orwell"));
        library.addBook(new Book(2, "Forrest Gump","Winston Groom"));

        System.out.println("All books: " + library.getAllBooks());
        System.out.println("Book with id= 1: " + library.getBookById(1));

        library.deleteBook(1);
        System.out.println("All books after deletion: " + library.getAllBooks());
    }
}
