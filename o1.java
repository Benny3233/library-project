public class o1 {
    private int id;
    String name ;
    int mark;

    public o1(int id , String name , int mark){
        this.id=id;
        this.name = name;
        this. mark =mark;
    }
    public char displayGrade()
    {
        if (mark>90){
            return 'A';
        }
        else if (mark>80){
            return 'B';
        }
        return '0';

    }
    public static void main(String [] args){
        o1 o =new o1(1,"ram",40);
        char c =o.displayGrade();
        System.out.println(c);
    }
}
