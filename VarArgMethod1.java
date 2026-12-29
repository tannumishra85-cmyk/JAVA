public class VarArgMethod1 
{
    public static void main(String... args)  // string[] args is same as string... args
    {
        m1(); // var-arg method will call
        m1(10,20); // var-arg method will call
        m1(10); // general method will call
    }


    // In general vaar-arg method will get least priority...  if no other method matched then var-arg will get chance
    public static void m1(int... arg)
    {
        System.out.println("This is var-arg method");
    }


    public static void m1(int i)
    {
        System.out.println("This is general method");
    }
    
}
