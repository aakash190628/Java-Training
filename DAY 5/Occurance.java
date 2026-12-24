
//find first and last occurance of element 
//arr[]={2,4,2,8,9,2,3}
//target=2 first and last find occurance  
//reverse travel not allowed

class Occurance 
{
    static void Search(int arr[],int target)
    {
        System.out.println("First occurance");
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                System.out.println("First occurence: "+i);
                break;
            }
        }
        System.out.println("last occurence");
        int l=-1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==target)
            {
                l=i;
            }
        }
        System.out.println("last occurence:"+l);
    }
    public static void main(String[] args) 
    {
        int arr[]={2,4,2,8,9,2,3};
        int target=2;

        Search(arr,target);
    }
}