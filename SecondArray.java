import java.util.Scanner;

public class SecondArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] arr={12,35,1,10,35};
        int second=Integer.MIN_VALUE;
        int large=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>large){
                second=large;
                large=arr[i];

            }else if (arr[i] > second &&
                     arr[i] != large) {
                second = arr[i];
            }
        }
        System.out.println("Second Largest = "
                           + second);

    }
    
}
