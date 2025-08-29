package Oops.library;

public class student extends user {

    student(int userId , String name){
        super(userId , name );
    }
            @Override
    public void borrowBook(Book book){
        if(book.getIsAvailable){
            book.setIsAvailable(false);
            System.out.println(book.getBookName()+"Succesfully borrowed ");
        }
        else{
            System.out.println("The book is not currently available ..."+"\n"+"Kindly try after some time");
        }
    }
            @Override
        public void returnBook(Book book){
            book.setIsAvailable(true);
            System.out.println("returned" + book.getBookName());

        }

    }
    

