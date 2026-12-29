public class MainMethod 
{
    // overloaded main method 
    // JVM will call string[] method only 
    public static void main(String[] args) 
    {
        System.out.println("Main method.. String[] ");

        main(new int[]{10,20,30});// overloaded main method calling..
    }

    // we need to call this method explicitly...
    public static void main(int[] args) 
    {
        System.out.println("Main method.. int[]");
    }
}

class child extends MainMethod
{
    // execute this class.. parent properties and behaviour will get execute 
}
