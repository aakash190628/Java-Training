
//create an array with{5,3,8,9,7,1,3}
//target is 9  with function void search(int arr[],int target)

class ArrayQuestion 
{
    static void search(int arr[],int target)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                System.out.println("Element found at index: "+i);
                return ;
            }
        }
        System.out.println("Element not found");
    }
    public static void main(String[] args) 
    {
        int arr[]={5,3,8,9,7,1,3};
        int target=9;
        search(arr,9);
    }
}

