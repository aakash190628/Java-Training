class Fibonacii 
{
    
    // using an function inside an iteration present
    
    // static void fibo(int n)
    // {
    //     int w=0,q=1;
    //     for(int i=0;i<=n;i++)
    //     {
    //         System.out.print(w+" ");
    //         int e=w+q;
    //         w=q;
    //         q=e;
    //     }
    // }

    // function with no iteration

    static int fibo(int n)
    {
        // Base case

        if (n==0 || n==1) return n;
        
        // Recursive case
        return fibo(n-1)+fibo(n-2);

    }
    public static void main(String[] args) 
    {
        int n=8;
        
        //using loop method
        
        // int a=0;
        // int b=1;

        // for(int i=0;i<=n;i++)
        // {
        //     System.out.print(a+" ");
        //     int c=a+b;
        //     a=b;
        //     b=c;
        // }

        // System.out.println(fibo(n));

        for(int r=0;r<=n;r++)
        {
            System.out.print(fibo(r)+" ");
        }
    } 
}

// memory overload 
// in recursion 
// solve by op
