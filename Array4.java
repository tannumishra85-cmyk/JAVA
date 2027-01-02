import java.util.Arrays;
import java.util.Scanner;


public class Array4 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];


        // taking input 
        System.out.print("Enter " + arr.length + " nos : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

       // printing array elements
       /* 
       
        System.out.print("Array elements are : ");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        */


        // Printing array using tostring()
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
    
}
