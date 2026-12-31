import java.util.Scanner;

public class GradeCalculator 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of five subjects : ");
        float s1 = sc.nextFloat();
        float s2 = sc.nextFloat();
        float s3 = sc.nextFloat();
        float s4 = sc.nextFloat();
        float s5 = sc.nextFloat();

        float total = (s1+s2+s3+s4+s5);

        float per = (total/500)*100;

        System.out.print("Total marks : " + total);
        System.out.println();

        System.out.print("Percentage : " + per);
        System.out.println();

        System.out.print("Grade is : ");
        if(per >= 90)
            System.out.println("A");
        else if(per >= 75)
            System.out.println("B");
        else if(per >= 60)
            System.out.println("C");
        else if(per >= 40)
            System.out.println("D");
        else
            System.out.println("F");

        sc.close();
        
    }
    
}
