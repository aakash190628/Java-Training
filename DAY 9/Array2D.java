
import java.util.Scanner;

class Array2D{

    static void display(int arr[][])
    {
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<4;j++)
            {
                System.out.print(arr[i][j]+"");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        
        //1D array: question based on 1D array

        //2D array: contain elements in table order
        //row and column order

        //declaration
        //data_type arrName[][]=new data_type[row][column]

        int mat[][]=new int[3][4];
        Scanner sc=new Scanner(System.in);

        for(int i=0;i<3;i++)
        {
            System.out.println("Row :"+(i+1));
            for(int j=0;j<4;j++)
            {
                System.out.println("Index :"+i+" "+j);
                mat[i][j]=sc.nextInt();
            }
        }

        display(mat);
    }
}