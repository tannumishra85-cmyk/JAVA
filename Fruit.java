import java.util.Scanner;

public class Fruit 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a fruit name : ");
        String fruit = sc.next();

        // enhanced switch-case
        switch (fruit) 
        {
            case "Mango" -> System.out.println("King of fruit"); 
            case "Apple" -> System.out.println("A sweet red fruit");
            case "Orange" -> System.out.println("Round fruit");
            case "Grapes" -> System.out.println("Small fruit");
            default -> System.out.println("Fruit is not avaliable");
        }
        sc.close();   
    }
    
}
