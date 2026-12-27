public class Array3 
{
    public static void main(String[] args) 
    {
        // It helps to store different types of data in a Array (in the form of objects)

        Object[] o = new Object[5];
        o[0] = new Object();
        o[1] = new String("Joe");

        for (Object object : o) 
        {        
            System.out.println(object);
        }
    }
}
