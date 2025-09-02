import java.io.*;
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private final String FILE_NAME = "library.txt";

    public Library() {
        books = new ArrayList<>();
        loadBooksFromFile();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added to library.");
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    // 🔹 Save books to file
    public void saveBooksToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(books);
            System.out.println("Library saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error saving library: " + e.getMessage());
        }
    }

    // 🔹 Load books from file
    @SuppressWarnings("unchecked") 
    private ArrayList<Book> loadBooksFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            ArrayList<Book> loadedBooks = (ArrayList<Book>) in.readObject();
            System.out.println("Library loaded from " + FILE_NAME);
            return loadedBooks;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading library: " + e.getMessage());
            return null;
        }
    }
}
