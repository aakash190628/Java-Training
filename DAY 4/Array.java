
class Array {


    static void insertionAtStart(int arr[], int val)
    {
        int arr1[] = new int[arr.length+1];

        for(int i = 0; i < arr.length; i++)
        {
            arr1[i+1] = arr[i];
        }

        arr1[0] = val;

        display(arr1);
    }

    static void insertionAtEnd(int arr[], int val)
    {
        int arr1[] = new int[arr.length+1];
        for(int i = 0; i < arr.length; i++)
        {
            arr1[i] = arr[i];
        }

        arr1[arr.length-1] = val; // O(1)
    }

    static void insertAtPosition(int arr[], int val, int pos)
    {
        int arr1[] = new int[arr.length+1];

        for(int i = 0; i < pos; i++)
        {
            arr1[i] = arr[i];
        }
        arr1[pos] = val;
        for(int i = pos+1; i < arr1.length; i++)
        {
            arr1[i] = arr[i];
        }
    }

    static void display(int arr[])
    {
        System.out.println();
        for(int i = 0 ; i < arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String args[])
    {
        // array is a collection of same type
        // data (same type data type)
        // which data in contigous manner
        // and its index start from 0
        // and last index n-1

        //syntax

        // datatype arrayName[] = {e1,e2,e3...};
        // datatype[] arrayName = {e1,e2,e3...};
        
        // int arr1[]; // declaration

        // int arr1[] = {1,2,3,4,5};
        // boolean arr2[] = new boolean[10]; // 0

        // for(int i = 0; i < arr2.length; i++)
        // {
        //     System.out.print(arr2[i]+" ");
        // }

        int arr1[] = {1,2,3,4,5,6};

        // insertion
        // at start
        int val = 11;

        display(arr1);

        insertionAtStart(arr1, val);

        
        
        
        



    }
}
