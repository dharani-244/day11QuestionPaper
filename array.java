public class array {
    public static void main(String[] args) {
        int[] arr={2,3,6,7,8,9,2};
        int sum=0;
        for(int i=0;i<arr.length ; i++){
            sum=sum+arr[i];
            i=i+1;
        }
        System.out.println(sum);
    }
    
}
