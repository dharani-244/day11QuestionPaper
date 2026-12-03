import java.util.Scanner;

public class first_last {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int last=num/num%10;
        int first=num;
        while(first>0){
            first=first/10;
        }
        System.out.println(first);
        System.out.println(last);
    }
    
}
