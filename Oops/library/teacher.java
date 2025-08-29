package Oops.library;

public class teacher extends user {

    public teacher(int usrId , String name ){
        super(usrId , name);
    }
            @Override
     public void borrowBook(Book book){
        if(book.isAvailable){
            book.setIsAvailable(false);
            System.out.println(book.getBookName()+"Succesfully borrowed "+ this.getName());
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
