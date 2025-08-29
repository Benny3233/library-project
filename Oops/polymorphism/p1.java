package Oops.polymorphism;





public class p1 {
    public int add(int a ,int b){
        return a+b;
    }
    public double add(double a , int b , double c ){
        return a+b+c;
    }

    public static void main(String [] args ){
        p1 p1 =new p1();
        int c =p1.add(2,3);
        System.out.println(c);
        double d =p1.add(2.5,7,5.67);
        System.out.println(d);


    }
    
}
