import java.util.Scanner;

public class NextPrime 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no: ");
        int n = sc.nextInt();
        n = n + 1;
        int i = 2;
        while((n!=i) && (n!=2))
            {
                if(n % i != 0)
                    i++;
                else
                {
                    n++;
                    i = 2;
                }
            }

       System.out.println("Next prime number : " + n);
        sc.close();
    }
    
}
