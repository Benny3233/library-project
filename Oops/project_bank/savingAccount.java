package Oops.project_bank;

public class savingAccount extends account{
    public double interestRate =0.03;

    public savingAccount(int accNo ,String name,double balance){
        super(accNo,name,balance);

    }
@Override
    public void deposit(double amount){
        setBalance(getBalance()+amount+(amount*interestRate));
        System.out.println("\n"+"Deposited" + amount +"currentBalance" +getBalance());
    }

@Override
    public void withdraw(double amount){
        if(getBalance()>amount){
            setBalance(getBalance()-amount);
            System.out.println("\n"+"Current Balance" + getBalance());
        }
         else{
            System.out.println("\n"+"Insufficient balance");
            return;
        }
        
    }
    
}
