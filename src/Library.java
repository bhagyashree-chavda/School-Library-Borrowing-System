import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private List<Book> allBooks = new ArrayList<>();
    private List<Member> allMembers = new ArrayList<>();
    private List<Loan> allLoans = new ArrayList<>();
    private Map<Member, List<Book>> borrowbooksMap = new HashMap<>();

    //Add a new book to the library
    public void addBook(Book book) {
        allBooks.add(book);
        System.out.println("Book added: " + book);
    }

    // add a new member
    public void addMember(Member member) {
        allMembers.add(member);
        System.out.println("Member registered: " + member);
    }

    // borrow a book
    public void borrowBook(Member member, Book book) {
        if (!allMembers.contains(member)) {
            System.out.println(" Member is  not registered: " + member.getName());
            return;
        }
        if (!allBooks.contains(book)) {
            System.out.println(" Book not found in library: " + book.getTitle());
            return;
        }
        if (book.isAvailable()) {
            System.out.println("Book already borrowed: " + book.getTitle());
            return;
        }
        Loan loan = new Loan(book, member);
        allLoans.add(loan);
        book.isAvailable();

        borrowbooksMap.computeIfAbsent(member, k -> new ArrayList<>()).add(book);

        System.out.println("✅ " + member.getName() + " borrowed \"" + book.getTitle() + "\".");
    }

    // 📘 Return a book
    public void returnBook(Member member, Book book) {
        if (!borrowbooksMap.containsKey(member) || !borrowbooksMap.get(member).contains(book)) {
            System.out.println("Member with id" + member.getId() + " has not borrowed the book with title " + book.getTitle());
            return;
        }

        // Make the book available again
        book.returnBook();
        borrowbooksMap.get(member).remove(book);

        // Remove from loan list
        allLoans.removeIf(loan -> loan.getMember().equals(member) && loan.getBook().equals(book));

        System.out.println("✅ " + member.getName() + " returned \"" + book.getTitle() + "\".");
    }

    // show all borrowings
    public void showBorrowings() {
        System.out.println("\n📗 Active Borrowings:");
        if (borrowbooksMap.isEmpty()) {
            System.out.println("No active borrowings.");
            return;
        }

        for (Map.Entry<Member, List<Book>> entry : borrowbooksMap.entrySet()) {
            System.out.println(entry.getKey().getName() + " borrowed:");
            for (Book b : entry.getValue()) {
                System.out.println("   - " + b.getTitle());
            }
        }
    }
    public void showAllBooks() {
        System.out.println("\n📚 Library Books:");
        for (Book b : allBooks) {
            System.out.println(" - " + b + (b.isBorrowed() ? " [Borrowed]" : " [Available]"));
        }
    }

    // show all members
    public void showAllMembers() {
        System.out.println("\n👥 Registered Members:");
        for (Member m : allMembers) {
            System.out.println(" - " + m);
        }
    }
}


