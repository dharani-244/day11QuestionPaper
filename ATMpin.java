import java.util.Scanner;

public class ATMpin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int correctpin=1234;
        int attempts=3;
        
        while(attempts>0){
            System.out.println("enter the pin 4 digits :");
        int pin=sc.nextInt();
        if(pin==correctpin){
            System.out.println("Acess granted");
            break;
        }else{
            attempts--;
            if(attempts>0){
                System.out.println("incorrect pin. remaining attempts :"+attempts);
            }
            else{
                System.out.println("Account locked");
            }
        }
    }
    }
    
}
