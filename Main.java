interface MyInterface
{
    /* Compiler will treat them as:
    * Public Abstract Void Method1();
    * Public Abstract Void Method2();
    */
   public void Method1();
   public void Method2();
}

class Main implements MyInterface
{
    /* This Class must have to Implement both the Abstrcat Methods
    * Else you will get Compilation Error
    * Try Removing One Method and see the error
    */
    public void Method1()
    {
        System.out.println("Implementation of Method1");
    }
    public void Method2()
    {
        System.out.println("Implementation of Method2");
    }
    public static void main(String arg[])
    {
        MyInterface obj = new Main();
        obj.Method1();
        obj.Method2();
        
    }
}