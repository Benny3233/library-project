package Oops.polymorphism;

public class p3 extends p2 {

    public void m1(){
        System.out.println("Hello");
    }
    public void m2(){
        super.m1();
    }
    public static void main(String [] args){
        p3 p1=new p3();
        p1.m1();
        p1.m2();
        
    }

}
