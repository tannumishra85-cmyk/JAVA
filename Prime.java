
import java.util.Scanner;

public class Prime
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no: ");
        int n = sc.nextInt();
        int i = 2;

        while (i<n) 
        {
            if(n%i==0)
                break;
            i++;            
        }
        if(n == i)
            System.out.println("Prime number");
        else
            System.out.println("Not a prime");

        sc.close();
    }
    
}

