import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. data get USING GET Method ");
            System.out.println("7. data get USING GET Method ");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter book author: ");
                    String author = scanner.nextLine();
                    library.addBook(new Book(title, author));
                    break;

                case 2:
                    library.showBooks();
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    title = scanner.nextLine();
                    Book book = library.searchBook(title);
                    if (book != null) {
                        System.out.println("Found: " + book);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter title to borrow: ");
                    title = scanner.nextLine();
                    book = library.searchBook(title);
                    if (book != null) {
                        book.borrow();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter title to return: ");
                    title = scanner.nextLine();
                    book = library.searchBook(title);
                    if (book != null) {
                        book.returnBook();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 6:
                    ApiClient.sendGetRequest();
                    break;
                case 7:

                    App.sendPostRequest();
                    break;
                case 8:
                    System.out.println("Saving and exiting...");
                    library.saveBooksToFile();
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
