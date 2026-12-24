
// import java.util.Scanner;

// class Wrapperclass
// {
//     public static void main(String[] args) 
//     {
        // ArrayList<Integer>arr=new ArrayList<>();
        // arr.add(20);
        // arr.add(10);
        // arr.add(12);
        // System.out.println(arr);

        //for loop:index based

        //it represent index not value 
        //so we can easily  manipulate value based on index

        // for(int i=0;i<arr.size();i++)
        // {
        //     System.out.print(arr.get(i)+" ");
        // }

        //for each : enhanced for loop :elemnet based

        // System.out.println();

        //it represent value not index
        //so manipulate is based on value

        // for(int i:arr)          
        // {
        //     System.out.print(i+" ");
        // }

        //double

        // ArrayList<Double>arr1=new ArrayList<>();

        //char

        // ArrayList<Character>arr2=new ArrayList<>();   

        // int arr[]=new int[5];
        // Scanner sc=new Scanner(System.in);
        // for(int i=0;i<arr.length;i++)
        // {
        //         arr[i]=sc.nextInt();
        // }

        // System.out.println("OUtput");
        // for(int i=0;i<arr.length;i++)
        // {
        //         System.out.print(arr[i]+" ");
        // }
        // System.out.println("Accesing the element: ");

        // System.out.println(arr[4]+" ");

        //hereit will show an error because it out of length

        // System.out.println("Accesing the element 6:"+arr[6]);


        //create an array of int taking using input
        //take 6 element as user input
        //display array
        //display only element at even index 
        //display only element at odd index
        //display elemnet in reverse order
        //calculate sum of all elements

//         Scanner sc=new Scanner(System.in);
//         int arr[]=new int[6];
//         System.out.println("Getting input");
//         for(int i=0;i<6;i++)
//         {
//             arr[i]=sc.nextInt();
//         }

//         System.out.println("Display an array");
//         for(int i=0;i<6;i++)
//         {
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();

//         System.out.println("Display an even index");
//         for(int i=0;i<6;i+=2)
//         {
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//         System.out.println("Display an odd index ");
//         for(int i=1;i<6;i+=2)
//         {
//             System.out.print(arr[i]+" ");
//         }

//         System.out.println();
//         System.out.println("Display in reverse order");

//         for(int i=5;i>=0;i--)
//         {
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println("");
//         System.out.println("Total of element");
//         int sum=0;
//         for(int i=0;i<6;i++)
//         {
//             sum+=arr[i];
//         }
//         System.out.println("Sum: "+sum);
//     }
// }


//same problem  with function method

import java.util.Scanner;
class ArrayExample
{
    static void displayArray(int[] arr) 
    {
        System.out.println("Display an element :");
        for (int i = 0; i < arr.length; i++) 
            {
            System.out.print(arr[i] + " ");
        }
    }

    static void displayEvenIndex(int[] arr) 
    {
        System.out.println("Even index elements:");
        for (int i = 0; i < arr.length; i += 2) 
        {
            System.out.print(arr[i] + " ");
        }
    }


    static void displayOddIndex(int[] arr) 
    {
        System.out.println("Odd index elements:");
        for (int i = 1; i < arr.length; i += 2) 
        {
            System.out.print(arr[i] + " ");
        }
    }


    static void displayReverse(int[] arr) 
    {
        System.out.println("Reverse order:");
        for (int i = arr.length - 1; i >= 0; i--) 
        {
            System.out.print(arr[i] + " ");
        }
    }

    static int calculateSum(int[] arr) 
    {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            sum = sum + arr[i];
        }
        return sum;
    }

    //Largest element in array

    static void LargerValue(int arr[])
    {
        int l=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(l<arr[i])
            {
                l=arr[i];
            }
        }
        System.out.println("Largest Element in arr: "+l);
    }

    //Smallest element inarray

    static void SmallerValue(int arr[])
    {
        int s=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(s>arr[i])
            {
                s=arr[i];
            }
        }
        System.out.println("Smallest element in array: "+s);
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        System.out.println("Getting input :");
        for (int i = 0; i < arr.length; i++) 
        {
            arr[i] = sc.nextInt();
        }

        displayArray(arr);

        displayEvenIndex(arr);

        displayOddIndex(arr);

        displayReverse(arr);

        int sum = calculateSum(arr);

        System.out.println("Sum = "+sum);

        LargerValue(arr);

        SmallerValue(arr);
        sc.close();
    }
}