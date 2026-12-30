        //create an 3*3 matrix
        //and print diagonal element(left and right) of matrix
        //using single for loop

class Diagonal {
    static void Diagonal(int arr[][])
    {
        // System.out.println("Left Diagonal");
        // for(int i=0;i<3;i++)
        // {
        //     System.out.print(arr[i][i]+" ");
        // }
        // System.out.println();
        // System.out.println("Right Diagonal");
        // for(int i=0;i<3;i++)
        // {
        //     System.out.print(arr[i][2-i]+" ");
        // }

        //print unique element


        System.out.println("Left Diagonal");
        for(int i=0;i<3;i++)
        {
            System.out.print(arr[i][i]+" ");
        }
        System.out.println();
        System.out.println("Right Diagonal");
        for(int i=0;i<3;i++)
        {
            if(i!=1)
            {
                System.out.print(arr[i][2-i]+" ");
            }
        }
    }
    public static void main(String[] args) {
        int mat[][]=
        {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        Diagonal(mat);
    }
}