public class CommandLineArg 
{
    public static void main(String[] args) 
    {
        // objective of command line argument : To customize behaviour of main method 

        for(int i = 0; i < (args.length) ; i++)
        {
            System.out.println(args[i]);
        }
    }
    
}
