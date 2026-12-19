class Methods 
{
    // 1.
    //no return and no parameter
    // static void add()
    // {
    //     int a=10;
    //     int b=20;
    //     System.out.println("sum:"+(a+b));
    // }

    //2.

    // no return and but paramter
    // static void add(int a,int b)
    // {

    //     System.out.println("sum:"+(a+b));
    // }
    

    //3.

    //no paramter but return
    // static int add()
    // {
    //     int a=20,b=10;
    //     return a+b;
    // }

    //4.

    // paramter and return type
    
    static int add(int a, int b)
    {
        return a+b;
    }

    public static void main(String[] args)
    {
        // c cpp python
        // function
        // it contains a block of code that can be use frequently
        // we can put repeated code inside a method and call it
        //whenever there is a need of it

        // paramter:requirement of method to run it
        // argument:values that we pass for parameter
        // return type:after method execution
        // at the end it will return some value or
        // maybe void

        // four ways to define function
        // 1.no parameter and no return type
        // 2.no parameter and return type
        // 3.parameter and no return type
        // 4. parameter and return type  

        //  int a=10;
        //  int b=20;
        //  int c=a+b;
        //  System.out.println(""+c);
        //  Scanner sc=new Scanner(System.in);

        // add(5,4);
        // System.out.println(add());
        System.out.println(add(5,10));
         
    }
    
}