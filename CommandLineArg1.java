public class CommandLineArg1 {
    public static void main(String[] args) {
        String[] argh = {"X", "Y" , "Z", "p"};
        args = argh;

        for (String string : argh) {
            System.out.println(string);
        }
    }
}
