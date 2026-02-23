class student{
    public int roll_no;
    public String name;
    student(int roll_no, String name)
{
    this.roll_no=roll_no;
    this.name=name;
}
}
public class greeks1 {
    public static void main(String[] args) {
       student[]arr;
       arr=new student[5];
       arr[0]=new student(1,"sushma");
       arr[1]=new student(2,"spoorti");
       arr[2]=new student(3,"sanjeeta");
       arr[3]=new student(4,"leena");
        
    }
    
}
