package Oops.project_bank;

public class currentAccount extends account {

    public double overDraftLimit =5000;

    public currentAccount(int accNo , String name , double balance){
        super(accNo,name,balance);

    }
@Override
     public void deposit(double amount){
        setBalance(getBalance()+amount);
        System.out.println("\n"+"Deposited" + amount +"currentBalance" +getBalance());
    }
@Override
    public void withdraw(double amount){
        if(getBalance()+overDraftLimit>=amount){
            setBalance(getBalance()+overDraftLimit-amount);
            System.out.println("\n"+"Current Balance" + getBalance());
        }
        else{
            System.out.println("\n"+"Insufficient balance");
            return;
        }
    
}
}
