import java.util.Scanner;
public class java {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        String a;
        a=sc.nextLine();
        char[]c=a.toCharArray();
        for(int i=0;i<c.length;i+=2){

        
        System.out.println(c[i]);
    }
}
}