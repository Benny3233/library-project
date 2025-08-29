package Oops.project_bank;


public abstract class account {

    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public account(int accountNumber , String accountHolderName , double balance ){
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;
    }

    public int getAccountNumber(){
        return accountNumber;
    }
    // public void setAccountNumber(int accountNumber){
    //     this.accountNumber=accountNumber;
    // }

      public String getAccountHolderName(){
        return accountHolderName;
    }
    // public void setAccountHolderName(String accountHolderName){
    //     this.accountHolderName=accountHolderName;
    // }

      public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance=balance;
    }

    abstract void deposit(double amount);

    abstract void withdraw(double amount);

    public void displayDetails(){
        System.out.println("accNumber:"+ accountNumber);
        System.out.println("accHolderName:"+ accountHolderName);
        System.out.println("balance:"+ balance);

    }

}


