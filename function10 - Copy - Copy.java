import java.util.Scanner;
public class function10 {
    public static double circumfence(int r){
        return 2 * 3.14* r * r;
    }
    //double is used for decimal number in java
    //like pi=3.142
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       int r=sc.nextInt(); 
       System.out.println(circumfence(r));
    }
}
