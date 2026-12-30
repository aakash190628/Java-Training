
//transpose the matix
//matrix transformation transpose

class TransposeMatrix 
{
    static void BeforeTranspose(int mat[][])
    {
        System.out.println("Before Transpose:");
        for(int i=0;i<mat.length;i++)
        {
            for(int j=0;j<mat.length;j++)
            {
                System.out.print(mat[i][j]+"  ");
            }
            System.out.println();
        }
    }
    static void Display(int mat[][])
    {
        // System.out.println("Transpose matrix ");
        // for(int i=0;i<mat.length;i++)
        // {
        //     for(int j=0;j<mat.length;j++)
        //     {
        //         System.out.print(mat[j][i]+"  ");
        //     }
        //     System.out.println();
        // }

        // we have different method
        System.out.println("After Transpose :");

        for(int i=0;i<mat.length;i++)
        {
            for(int j=i+1;j<mat[0].length;j++)
            {
                int temp=mat[i][j];
                mat[i][j]=mat[j][i];
                mat[j][i]=temp;
            }
        }

        for(int i=0; i<mat.length; i++)
        {
            for(int j=0; j<mat[0].length; j++)
            {
                System.out.print(mat[i][j] + "  ");
            }
            System.out.println();
        }

        // this another apporaach for transpose
    }
    public static void main(String[] args) 
    {
        int mat[][]=
        {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        BeforeTranspose(mat);
        Display(mat);
    }
}
