public class StaticVar {
    static int x = 10;
    int y = 20;
    public static void main(String[] args)
    {
        StaticVar s1 = new StaticVar();
        s1.x = 999;

        StaticVar s2 = new StaticVar();

        System.out.println(s2.x + "..." + s2.y);

    }
}

// only one copy will be created for static variables and shared by all objects.