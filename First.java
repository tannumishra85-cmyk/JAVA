/*
Here class First is not public so we can rename the class and we won't get any error 
but, if my class declared with public modifier when we must have to take class name as same as file name (.java)
*/
class First
{
    public static void main(String[] args)
    {
        System.out.println("First java program");
    }
}

/*
In a single java file we can declare multiple classes.. and it is completely oky.. by compiler and JVM 

we compile java file(Compilation will be done by Compiler).. but execute class seperately (execution will be done by JVM)

*/
class A{
    public static void main(String[] args){
        System.out.println("Method of class A");
    }
}


