public class VarArgMethod {
    // It will take any number of argument...
    public static void sum(int... args) 
    {
        int total = 0;
        for (int i : args) {
            total += i;
        }
        System.out.println("Sum is : "+ total);
        
    }
    public static void main(String[] args) 
    {
        sum();
        sum(10, 20, 3);
        sum(78, 76, 8, 3, 46, 89);
    }
}
