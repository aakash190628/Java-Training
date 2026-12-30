class FunctionSubArray 
{
    static void maxSubArray(int nums[]) 
    {
        int m = nums[0];
        int c = nums[0];
        int s = 0;
        int e = 0;
        int t = 0;
        for(int i = 1; i < nums.length; i++)
        {
            if(nums[i] > c + nums[i])
            {
                c = nums[i];
                t = i;
            }
            else
            {
                c += nums[i];
            }
            if(c > m)
            {
                m = c;
                s = t;
                e = i;
            }
        }
        System.out.println("Maximum Sum : " + m);
        System.out.println("Start Index : " + s);
        System.out.println("End Index : " + e);
        System.out.println("Subarray : ");
        for(int i = s; i <= e; i++)
        {
            System.out.print(nums[i] + " ");
        }
    }
    public static void main(String[] args) 
    {
        int arr[] = {2,3,4,5,-1,-5,2,-3,-5,1};
        maxSubArray(arr);
    }
}