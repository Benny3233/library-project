package Oops.encapsulation;
public class bank {
    private int accNum;
    private String name ;
    private double balance;
    public char accType;

    public bank(int accNum,String name,double balance , char accType){
        this.accNum=accNum;
        this.name=name;
        this.balance=balance;
        this.accType=accType;
    }
    public void getAccNum(){
        this.accNum=accNum;
    }
      public String getName(){
        return name ;
    }

    public void setName(String name ){
        this.name=name;
    }
      public void getBalance(){
        this.balance=balance;
    }
      public void getAccType(){
        this.accType=accType;
    }

    // public String  toString(){
    //     return ""+accNum + "" +name +"" + balance +"" +accType+ "";
    //     }

    

}