import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=0;
        int b=1;
        int n=sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        for(int i=0;i<=n;i++){
            int c=a+b;
            a=b;
            b=c;
            
            System.out.println(c);
        }
    }
    
}
