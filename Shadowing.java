public class Shadowing 
{
    static int x = 10;
    public static void main(String[] args) 
    {
        System.out.println(x); // 10

        int x = 40; 

        System.out.println(x); // 40
        
    }
    
}

// Two variable with same name in a scope that overlaps.
