//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        Book b1 = new Book("Java Basics", "James Gosling", "111");
        Book b2 = new Book("Selenium Guide", "Simon Stewart", "222");
        library.addBook(b1);
        library.addBook(b2);

        // Add members
        Student s1 = new Student("S001", "Alice", 1);
        Teacher t1 = new Teacher("T101", "Mr. John", 2);
        library.addMember(s1);
        library.addMember(t1);

        // Borrow books
        library.borrowBook(s1, b1);
        library.borrowBook(t1, b2);

        // Show current borrowings
        library.showBorrowings();

        // Return one book
        library.returnBook(s1, b1);

        // Show updated borrowings and available books
        library.showBorrowings();
        library.showAllBooks();
    }

    }
