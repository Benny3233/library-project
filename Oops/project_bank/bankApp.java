package Oops.project_bank;

public class bankApp {
    public static void main(String [] args){
        account acc1 =new savingAccount(1, "Ram", 1000);
        account acc2 =new currentAccount(2, "Sid", 10000);
            System.out.println("savingsAcounnt"+"\n");
       acc1.displayDetails();
        acc1.deposit(1000);
        acc1.withdraw(1900 );
        acc1.displayDetails();
System.out.println("\n"+"*****************************************");
System.out.println("\n"+"current account");

          acc2.displayDetails();
        acc2.deposit(1000);
        acc2.withdraw(17000 );
        acc2.displayDetails();
    }

}
