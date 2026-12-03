import java.util.Scanner;

public class Missingelement_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int sum=0;
        System.out.println("array elements :");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }
        int total=((n+1)*(n+2))/2;
        int Missing=total-sum;
        System.out.println("missing element in array :"+Missing);
        
    }
}
