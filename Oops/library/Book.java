package Oops.library;

public class Book {

   private String bookId;
    private String bookName;
    private String bookAuthor;
    private boolean isAvailable= true;
 
   book(String bookId, String bookName , String bookauthor ){
    this.bookId=bookId;
    this.bookName=bookName;
    this.bookAuthor=bookauthor;
   }
   
   public String getBookId(){
    return bookId;
   }
   public String getBookName(){
    return bookName;
   }
   public String getBookAuthor(){
    return bookAuthor;
   }
   public boolean getIsAvailable(){
    return isAvailable;
   }

    public void setIsAvailable(boolean Available){
    this.isAvailable=Available;
   }
}

