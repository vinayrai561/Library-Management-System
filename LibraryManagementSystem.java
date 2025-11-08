
import java.util.HashMap;
import java.util.Scanner;
class Student {
    String name;
    int id;
}
class Book {
    int id;
    String name;
    String author;
    int status;
    int studentID;
    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.status = 1;
        this.studentID = -1;
    }
}
class LinkedList {
    Book book;
    LinkedList next;
    LinkedList(Book book) {
        this.book = book;
        this.next = null;
    }
}
public class LibraryManagementSystem {
    private static LinkedList library = null;
    private static HashMap<Integer, LinkedList> hashLibrary = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);
    private static void ADD() {
        System.out.println("\nBOOK ADD SECTION\n");
        System.out.print("Enter book id: ");

        int bookId = scanner.nextInt();
        if (hashLibrary.containsKey(bookId)) {
            System.out.println("ERROR: Book id is already present");
            return;
        }
        System.out.print("Enter book title: ");
        scanner.nextLine(); // Consume newline
        String bookName = scanner.nextLine();
        System.out.print("Enter book author: ");
        String bookAuthor = scanner.nextLine();
        Book book = new Book(bookId, bookName, bookAuthor);
        LinkedList newBook = new LinkedList(book);
        if (library == null) {
            library = newBook;
        } else {
            LinkedList curr = library;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newBook;
        }
        hashLibrary.put(bookId, newBook);
        System.out.println("Book added successfully");
    }
    private static void SEARCH() {
        System.out.println("\nSEARCH SECTION");
        System.out.println("1: Search a book by Book ID");
        System.out.println("2: Search a book by Name");
        System.out.print("Enter your choice: ");
        char choice = scanner.next().charAt(0);
        if (choice == '1') {
            System.out.print("Enter Book Id: ");
            int ID = scanner.nextInt();
            if (hashLibrary.containsKey(ID)) {
                DisplayBook(hashLibrary.get(ID).book);
            } else {
                System.out.println("Book not found");
            }
        } else if (choice == '2') {
            System.out.print("Enter Book Name: ");
            scanner.nextLine(); // Consume newline

            String bookName = scanner.nextLine();
            if (library == null) {
                System.out.println("Book not found");
                return;
            }
            LinkedList curr = library;
            boolean found = false;
            while (curr != null) {
                if (curr.book.name.equals(bookName)) {
                    System.out.println("Found!!");
                    DisplayBook(curr.book);
                    found = true;
                    break;
                }
                curr = curr.next;
            }
            if (!found) {
                System.out.println("Book not found");
            }
        }
    }
    private static void ISSUE() {
        System.out.println("\nBOOK ISSUE SECTION\n");
        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Enter Book ID: ");
        int bookId = scanner.nextInt();
        if (hashLibrary.containsKey(bookId)) {
            LinkedList curr = hashLibrary.get(bookId);
            if (curr.book.status == 1) {
                curr.book.status = 0;
                curr.book.studentID = studentId;
                System.out.println("Book issued successfully");
            } else {
                System.out.println("Book already issued");
            }
        } else {
            System.out.println("Book not found");
        }
    }
    private static void RETURN() {
        System.out.println("\nBOOK RETURN SECTION\n");
        System.out.print("Enter Book ID to return: ");

        int bookId = scanner.nextInt();
        if (hashLibrary.containsKey(bookId)) {
            LinkedList curr = hashLibrary.get(bookId);
            if (curr.book.status == 0) {
                curr.book.status = 1;
                curr.book.studentID = -1;
                System.out.println("Book returned successfully");
            } else {
                System.out.println("Book is not issued");
            }
        } else {
            System.out.println("Book not found");
        }
    }
    private static void DISPLAY() {
        System.out.println("\nList of all books\n");
        LinkedList curr = library;
        int bookCount = 0;
        while (curr != null) {
            System.out.println("----------------------------------------");
            System.out.println(++bookCount + " " + curr.book.name);
            System.out.println("----------------------------------------");
            curr = curr.next;
        }
        System.out.println("Total books in Library are: " + bookCount);
    }
    private static void DELETE() {
        System.out.println("\nBOOK DELETE SECTION\n");
        System.out.print("Enter Book ID to delete: ");
        int bookId = scanner.nextInt();
        if (hashLibrary.containsKey(bookId)) {
            LinkedList curr = library;
            LinkedList prev = null;
            while (curr != null && curr.book.id != bookId) {
                prev = curr;
                curr = curr.next;
            }
            if (curr != null) {
                if (prev != null) {
                    prev.next = curr.next;
                } else {

                    library = curr.next;
                }
                hashLibrary.remove(bookId);
                System.out.println("Book deleted successfully");
            } else {
                System.out.println("Book not found in Library");
            }
        } else {
            System.out.println("Book not found in Library");
        }
    }
    private static void DisplayBook(Book book) {
        System.out.println("\nBook ID: " + book.id);
        System.out.println("Book Name: " + book.name);
        System.out.println("Book Author: " + book.author);
        System.out.println("Status: " + (book.status == 1 ? "Available" : "Issued"));
        if (book.status == 0) {
            System.out.println("Issued to Student ID: " + book.studentID);
        }
    }
    public static void main(String[] args) {
        while (true) {
            System.out.println("WELCOME TO LIBRARY MANAGEMENT SYSTEM\n");
            System.out.println("1: ADD BOOK");
            System.out.println("2: SEARCH BOOK");
            System.out.println("3: ISSUE BOOK");
            System.out.println("4: RETURN BOOK");
            System.out.println("5: LIST ALL BOOKS");
            System.out.println("6: DELETE BOOK");
            System.out.println("7: EXIT");
            System.out.print("\nEnter your choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1: ADD(); break;
                case 2: SEARCH(); break;
                case 3: ISSUE(); break;
                case 4: RETURN(); break;
                case 5: DISPLAY(); break;
                case 6: DELETE(); break;
                case 7:
                    System.out.println("\nTHANK YOU\n");
                    return;
                default:
                    System.out.println("Invalid choice, please try again");
            }

        }
    }
}
