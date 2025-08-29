package Oops.library;
import java.util.*;

public class library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
        System.out.println("Books added "+book.getBookName());

    }

    public void showAvailableBooks(){
        System.out.println("available books");
        for(Book b : books){
            if(b.isAvailable()){
                System.out.println(b.getBookId()+"-"+ b.getBookName());
            }
        }
    }


    
}
