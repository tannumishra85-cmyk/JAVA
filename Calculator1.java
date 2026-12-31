import java.util.Scanner;

public class Calculator1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter operator (+, - , * , / , %) : ");
        char op = sc.next().trim().charAt(0);

        switch (op) 
        {
            case '+':
                System.out.println("Enter two number : ");
                int a = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("Sum is : " + (a+b));
                break;

            case '-':
                System.out.println("Enter two number : ");
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println("Difference is : " + (a-b));
                break;
            
            case '*':
                System.out.println("Enter two number : ");
                a = sc.nextInt();
                b = sc.nextInt();
                System.out.println("Sum is : " + (a*b));
                break;
            
            case '/':
                System.out.println("Enter two number : ");
                a = sc.nextInt();
                b = sc.nextInt();
                if(b != 0)
                    System.out.println("Quoteint : " + (a/b));
                else
                    System.out.println("Division by 0 is not possible");
                break;
        
            case '%':
                System.out.println("Enter two number : ");
                a = sc.nextInt();
                b = sc.nextInt();
                if(b != 0)
                    System.out.println("Remainder : " + (a%b));
                else
                    System.out.println("Division by 0 is not possible");
                break;
        
        
            default:
                System.out.println("Invalid operator");
                break;
        }

    sc.close();
        
    }
}