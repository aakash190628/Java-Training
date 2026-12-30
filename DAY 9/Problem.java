
//take user input for each index
//print matrix in reverse order
//sum of all matrix element

class Problem 
{

    // static void reverse(int arr[][])
    // {
    //     System.out.println("Reverse matrix :");
    //     for(int i=3;i>=0;i--)
    //     {
    //         for(int j=3;j>=0;j--)
    //         {
    //             System.out.print(arr[i][j]+" ");
    //         }
    //         System.out.println();
    //     }
    // }

    // static void sum(int arr[][])
    // {
    //     int t=0;
    //     for(int i=0;i<4;i++)
    //     {
    //         for(int j=0;j<4;j++)
    //         {
    //             t+=arr[i][j];
    //         }
    //     }
    //     System.out.println("Sum of Array :"+t);
    // }

    static void display(int arr[][])
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) 
    {
        // int mat[][]=new int[4][4];
        // Scanner sc= new Scanner(System.in);
        // for(int i=0;i<4;i++)
        // {
        //     System.out.println("Row :"+i);
        //     for(int j=0;j<4;j++)
        //     {
        //         System.out.println("Index :"+i+" "+j);
        //         mat[i][j]=sc.nextInt();
        //     }
        // }

        //jagged array

        int mat[][]={
            {1,2},
            {4,5,6},
            {7,8,9,10}
        };

        display(mat);

        // reverse(mat);
        // sum(mat);
    }
    
}
