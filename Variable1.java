public class Variable1 {
    int x = 10; // primitive - instance variable
    public static void main(String[] args) 
    {
        Variable1 v = new Variable1(); // reference - local variable
        v.m1();
        System.out.println(v.x);   
    }
    public void m1()
    {
        System.out.println(x);
    }
}
