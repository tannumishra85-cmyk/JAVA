import java.util.ArrayList;
import java.util.Scanner;

public class ArrayList1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        int length = 5;
        System.out.print("Enter " + length + " elements : ");
        for(int i = 0; i < length ; i++){
            list.add(sc.nextInt());
        }

        System.out.println(list);
        sc.close();
    }
    
}
