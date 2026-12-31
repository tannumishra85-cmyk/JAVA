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


        // b++ and b + 1 is not same thing -----------------------------------------------

        byte b = 23;
        b++;              // internally type-casted          
        System.out.println(b); 

        // here we can't write b = b + 1 explicitly 
        // In java, if we apply arithmetic operator between two variables a and b
        //  then result type is always max(int, type of a, type of b.
        // b = b + 1 , max(int,byte,int) >> int... and we can't assign int into byte 

        b = (byte)(b + 1);
        System.out.println("Type-casted value : " + b);

    }

    
}
