class DSAQuestion
{

    //arr1[]={1,3,5};
    //arr2[]={2,4,6};
    //arr3[]={1,2,3,4,5,6};
    //tc=O(n+m)=O(n)
    //sc=O(n)

    static void mergeTwoArray(int arr1[],int arr2[])
    {
        int n=arr1.length;
        int m=arr2.length;
        int result[]=new int [n+m];
        int i=0;
        int j=0;
        int k=0;
        while(i<n && j<m)
        {
            if(arr1[i]<arr2[j])
            {
                result[k]=arr1[i];
                i++;
            }
            else
            {
                result[k]=arr2[j];
                j++;
            }
            k++;
        }
        while(i<n)
        {
            result[k]=arr1[i];
            i++;
            k++;
        }
        while(j<n)
        {
            result[k]=arr2[j];
            j++;
            k++;
        }
        for(int x=0;x<result.length;x++)
        {
            System.out.print(result[x]+" ");
        }
    }
    public static void main(String[] args) {
        int arr1[]={1,3,5};
        int arr2[]={2,4,6};
        mergeTwoArray(arr1, arr2);
        
    }
}