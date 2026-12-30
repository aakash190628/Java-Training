class Sales 
{
    public static void main(String[] args) 
    {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int m = prices[0];
        int ma = 0;
        for (int i = 1; i < prices.length; i++) 
        {
            ma = Math.max(ma, prices[i] - m);
            m = Math.min(m, prices[i]);
        }
        System.out.println(ma);
    }
}