
class ArrayProblem
{
    static void display(int arr[])
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static void reverse_array(int arr[], int left, int right)
    {
        while(left < right)
        {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args)
    {
        int arr[] = {3, 5, 9, 1, 4, 6};
        System.out.println("Original Array:");
        display(arr);
        reverse_array(arr, 0, arr.length - 1);
        System.out.println("Reverse an array:");
        display(arr);
    }
}
