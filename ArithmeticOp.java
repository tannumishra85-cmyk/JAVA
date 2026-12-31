public class ArithmeticOp 
{
    public static void main(String[] args) 
    {
        int a = 10;
        int b = 20;
        int c = 0 ;

        System.out.println("a + b = " + (a+b));
        System.out.println("a - b = " + (a-b));
        System.out.println("a * b = " + (a*b));
        System.out.println("a / 2 = " + (a/2));
        
        System.out.println("a / 0.0 = " + (a/0.0)); // Infinity

        

        System.out.println("0.0 / 0.0 = " + (0.0/0.0)); // NaN - Not a Number

        System.out.println("b / c = " + (b/c)); // Run-time Exception
    }
}
























