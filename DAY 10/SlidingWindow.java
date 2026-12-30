class SlidingWindow
{
    static int fixedWindow(int arr[],int k)
    {
        int l=0;  //to decrease size of window
        //when condition reached so that we can entertain new elements
        
        int sum=0;
        int maxSum=0;
        for(int r=0;r<arr.length;r++)
        {
            //right :to add new element in sliding window to fulfill
            //same condition
            sum+=arr[r];

            if((r-l+1)==k)  //to check window size
            {
                maxSum=Math.max(sum,maxSum);


                sum-=arr[l];
                //to remove left element from sum
                //store element when window size reached

                l++;  //move left try one so that we can add new
                //element
            }
        }
        return maxSum;
    }
    public static void main(String[] args) 
    {
        int arr[]={1,2,3,4,5};
        int k=3;
        System.out.println(fixedWindow(arr, k));
    }
}