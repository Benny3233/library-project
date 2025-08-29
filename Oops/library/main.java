package Oops.library;

public class main  {
    public static void main(String [] args){

    library l1=new library();
        book b1 = new book("100","java","JamesGosling");
        book b2 = new book("101","Python","Guido");

        l1.addBook(b1);
        l1.addBook(b2);

        

        user u1=new student(1,"Ram");
        user u2=new teacher(2,"sid");

        l1.showAvailableBooks();


u1.borrowBook(b1);
u2.borrowBook(b1);

u1.returnBook(b1);
u2.borrowBook(b1);

l1.showAvailableBooks();



    }
    
}
