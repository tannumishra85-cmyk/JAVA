public class Variable2 {
    int x;
    double d;
    boolean b;
    String s;

    // static variables
    static int num = 688;
    public static void main(String[] args) 
    {
        Variable2 v =  new Variable2();

        // JVM will provide default values for instance variables (object level variables and attributes) 
        // (for static variables also)

        System.out.println(v.x);
        System.out.println(v.d);
        System.out.println(v.b);
        System.out.println(v.s);
        
        // ways to access static variables : -
        //System.out.println(v.num);
        System.out.println(num);
        System.out.println(Variable2.num);

    }    
}

