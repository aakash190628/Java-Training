class ConceptSubArray 
{
    //print starting and ending index of maximum subarray
    //and print subarray

    
    static int maxSubArray(int nums[])
    {
        int m=nums[0];
        int c=nums[0];
        for(int i=0;i<nums.length;i++)
        {
            c=Math.max(nums[i],c+nums[i]);
            m=Math.max(c,m);
        }
        return m;
    }
    public static void main(String[] args) {
        int arr[]={-2,-1,-3,-4,5,2,1,-5,4};
        System.out.println("Maximum Sum:"+maxSubArray(arr));
    }

}
