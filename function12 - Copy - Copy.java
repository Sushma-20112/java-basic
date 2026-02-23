import java.util.Scanner;
public class function12{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a;
        int b;
        a=sc.nextInt();
        b=sc.nextInt();
        while(a != b){
            if(a>b){
            a=a-b;
            }else{
                b=b-a;
            }     
            //gcd=greatest common divisor of 2 numbers
           }
           System.out.println("GCD:"+a);
    }
}