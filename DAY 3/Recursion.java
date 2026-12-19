import java.util.Scanner;

class Recursion
{
    static void count(int n)
    {
        //condition 1
        // Base case

        //if (n==0) return ;

        // Recursive case

        //count(n-1);
        //System.out.println(n+"");
        
        //condition 2

        //Base case

        if (n==0) return ;

        //Recursive case
        System.out.println(n+"");

        count(n-1);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt();
        count(n);
        sc.close();
    }
}