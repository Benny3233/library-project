package Oops.library;

public abstract class user {
    protected int userId;
    protected String name;
    
    user(int userId,String name ){
        this.userId=userId;
        this.name=name;
    }

    public abstract void borrowBook(Book book );

    public abstract void returnBook(Book book);

    public String getName(){
        return name;
    }

    

}
