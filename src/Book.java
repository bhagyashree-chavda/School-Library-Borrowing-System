public class Book {
    private final String id;
    private final  String title;
    private final  String author;
    private  boolean isAvailable;
    private boolean isBorrowed;

    public  Book(String id, String title , String author)
    {
        this.id = id ;
        this.title = title;
        this.author = author ;
        this.isAvailable = true;
    }
     public  String getId(){ return  id ; }
     public  String getTitle(){ return  title ;}
     public  String getAuthor(){ return author ;}
     public  boolean isAvailable(){ return  isAvailable ; }
    public boolean isBorrowed() { return isBorrowed; }


    public  void setIsAvailable(boolean available)
    {
        this.isAvailable= available;
    }
    public void returnBook() {
        this.isBorrowed = false;
    }

    @Override
    public String toString() {
        return  "Book id : " +id + ", title : " + title + ", author " +author+ ", isAvailable" +isAvailable ;
    }


}
