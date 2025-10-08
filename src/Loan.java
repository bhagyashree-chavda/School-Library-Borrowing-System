import java.time.LocalDate;

public class Loan {
    private  final  Book book ;
    private  final  Member member;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private boolean isReturned;

    public  Loan( Book book , Member member)
    {
        this.book = book;
        this.member = member;
        this.borrowDate = LocalDate.now();
        this.dueDate= borrowDate.plusDays(14);
        this.isReturned = false ;
    }
    public Book getBook() { return  book ;}
    public  Member getMember() { return   member;}
    public LocalDate getBorrowDate(){ return borrowDate;}
    public  LocalDate getDueDate() { return  dueDate ;}
    public  boolean isReturned() { return  isReturned ;}


    public void setIsReturned(boolean returned) {
        isReturned = returned;
    }
}

