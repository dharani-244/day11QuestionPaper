import java.util.Scanner;

public class weeklysal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("regular hours :");
        int hours=sc.nextInt();
         double salary;

        if(hours<=40){
            salary=hours*200;
        }
        else{
            salary=(hours*200)+((hours-40)*300);
        }
        System.out.println("total salary :"+salary);
    }
    
}
