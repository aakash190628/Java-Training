class DsQuestions {

    static void display(int arr[]) {
        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    static void reverseSubArray(int arr[], int l, int R) {

        while (l < R) {

            int temp = arr[l];
            arr[l] = arr[R];
            arr[R] = temp;

            l++;
            R--;  // Move right pointer towards left
        }
    }

    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);

        int arr[] = {1, 2, 3, 4, 5, 6, 8};

        // System.out.println("Enter a left: ");
        // int l = sc.nextInt();

        // System.out.println("Enter a right: ");
        // int R = sc.nextInt();

        display(arr);

        reverseSubArray(arr, 1, 5);

        display(arr);
    }
}










class DSAQuestions{

    static void display(int arr[])
    {
        System.out.println();
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    static void reverseSubArray(int arr[], int left, int right)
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


// arr1[] = {1,3,5,7};
// arr2[] = {2,4,6};
// result[] = {1,2,3,4,5,6};
// TC = O(n+m) = O(n)
// SC = O(n)

    static void mergeTwoArray(int arr1[], int arr2[])
    {
        int n = arr1.length;
        int m = arr2.length;

        int result[] = new int[n+m];

        int i = 0, j = 0, k = 0;

        while(i < n && j < m)
        {
            if(arr1[i] <= arr2[j])
            {
                result[k++] = arr1[i++];
            }
            else
            {
                result[k++] = arr2[j++];
            }
        }

        while(i < n)
        {
            result[k++] = arr1[i++];
        }

        while(j < m)
        {
            result[k++] = arr2[j++];
        }

        display(result);
    }

    public static void main(String[] args) {
        
        int arr1[] = {1,3,5,7,9};
        int arr2[] = {2,4,6,8,10};
        
        mergeTwoArray(arr1, arr2);
        // display(arr);
        // reverseSubArray(arr,1,5);
        // display(arr);
    }
}