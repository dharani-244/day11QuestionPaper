import java.util.Scanner;

public class countArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size :");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int positive=0,negative=0,zero=0;
        for(int i=0;i<n;i++){
            if(arr[i]<0){
                negative++;
            }
            else if(arr[i]>0){
                positive++;
            }else{
                zero++;
            }
        }
        System.out.println("positive values :"+positive);
        System.out.println("negative values :"+negative);
        System.out.println("ZEROs in array :"+zero);
        
    }
    
}
