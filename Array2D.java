import java.util.Arrays;
import java.util.Scanner;

public class Array2D {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[2][2];


        // taking input 9
        System.out.println("Enter elements : ");
        for (int row = 0; row < arr.length; row++) {
           for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = sc.nextInt();
           } 
        }


        // printing array elements using toString()
        for (int row = 0; row < arr.length; row++) {
            System.out.println(Arrays.toString(arr[row]));

        }
        sc.close();
    }
}
