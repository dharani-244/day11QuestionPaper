import java.util.Scanner;

public class totalSellingPrice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter cost :");
        int cost=sc.nextInt();
        System.out.println("enter profit :");
        double profit=sc.nextInt();
        double sellingPrice=cost+(cost*profit)/100;

        System.out.println("selling price :"+sellingPrice);
    }
    
}
