public class Calculator1
{
    public static void main(String[] args)
    {
        add(10,20);
        sub(500, 30);
        mul(100, 56);
        div(12, 4);
        div(123,0);
    }

    public static void add(int number1, int number2)
    {
        System.out.println("Sum of "+ number1 + " " + number2 + " is : " + (number1+number2));
    }

    public static void sub(int number1, int number2)
    {
        System.out.println("Difference of "+ number1 + " " + number2 + " is : " + (number1-number2));
    }

    public static void mul(int number1, int number2)
    {
        System.out.println("Product of "+ number1 + " " + number2 + " is : " + (number1*number2));
    }

    public static void div(int number1, int number2)
    {
        if(number2 == 0)
            System.out.println("Division by 0 : Not defined");
        else
            System.out.println("Division of "+ number1 + " " + number2 + " is : " + (number1/number2));
    }
}