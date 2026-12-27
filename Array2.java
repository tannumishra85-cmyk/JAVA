public class Array2
{
    int[] number;
    public static void main(String[] args) {
        int[] x = {12, 23, 45, 56, 78};
        char[] ch = {'A', 'B', 'C'};
        
        // assigning one array to another array both dimension and types must be matched but sizes are not required to match,
        // beacuse internal elements won't be copied, just reference variables will be reassigned.
        int[] y = x;


        System.out.println("char array elements :");
        for (char c : ch) {
            System.out.println(c);
        }


        System.out.println("int array elements :");
        for (int i : y) {
            System.out.println(i);
        }

        System.out.println("Uninitialized array : ");
        Array2 a = new Array2();
        System.out.println(a.number);
    }
}