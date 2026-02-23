import java.util.Scanner;
public class Function09 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age;
        age=sc.nextInt();
        if(age>18){
            System.out.println("is eligible to vote");
        }
        else{
            System.out.println("not eligible for vote");
        }
    }
}
