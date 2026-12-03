import java.util.Scanner;

public class ArrayRotation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int r=sc.nextInt();
        for(int i=0;i<r;i++){
            int first=arr[0];
        
        for(int j=0;j<n;j++){
            arr[j]=arr[j+1];
        }
        arr[n-1]=first;
    }
    System.out.println("array after left rotation :");
    for(int num:arr){
        System.out.println(num+" ");
    }
    sc.close();

    }
    
}
