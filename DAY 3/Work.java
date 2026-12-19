
import java.util.Scanner;


//  Q1  print given number from 1 to n
//  Q2 sum of digit and count number of digit

// Q1

// class Work 
// { 
//     static void count(int a)
//     {
//         if(a==0) return;
//         count(a-1);
//         System.out.println(a);
//     }

//     public static void main(String[] args) 
//     {
//         Scanner sc=new Scanner(System.in);
//         int a=sc.nextInt();
//         count(a);
//     }
// }

//Q2

class Work
{
    // Sum of digit
    static int total(int a) 
    {
        if(a==0) return 0;
        return (a%10)+total(a/10); 
    }
    // count of digit
    static int count(int a) 
    {
        if(a==0) return 0;
        return 1+count(a/10);     
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("total: "+total(a));
        System.out.println("count: "+count(a));
    }
}