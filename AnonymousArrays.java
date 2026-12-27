public class AnonymousArrays 
{
    public static void main(String[] args) 
    {
        sum(new int[]{10, 20, 30}); //nameless array(for instant use)
    }
    public static void sum(int[] x)
    {
        int total = 0;
        for (int i : x) 
        {
            total = total + i;
        }
        System.out.println("The sum is : " + total);
    }
}
