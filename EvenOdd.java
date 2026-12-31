import java.util.Scanner;

public class EvenOdd 
{
    public static void main(String[] args) 
    {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        if(num % 2 == 0)
        {
            if(num > 0)
                System.out.println("Positive - Even number");
            else if(num < 0)
                System.out.println("Negative - Even number");
            else
                System.out.println("Zero");
        }
        else
        {
            if(num > 0)
                System.out.println("Positive - Odd number");
            else if(num < 0)
                System.out.println("Negative - Odd number");
        }

        sc.close();
    }
    
}
