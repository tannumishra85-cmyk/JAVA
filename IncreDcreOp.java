public class IncreDcreOp 
{
    public static void main(String[] args) 
    {
        int x = 100;

        System.out.println("Pre-incrememted : " + (++x));
        System.out.println("Post-incrememted : " + (x++));
        System.out.println("Pre-decrememted : " + (--x));
        System.out.println("Post-decrememted : " + (x--));

        // we can apply these operators only for variables not for constant value (++(++x))/ (++10) is not allowed in java
    }

    
}
