

//union using set method 

import java.util.HashSet;

class Solution {
    public static void main(String[] args) {
        int arr1[]={1,2,2,3,4};
        int arr2[]={3,1,2,4};
        HashSet<Integer> set=new HashSet<>();
        for(int i:arr1)
        {
            set.add(i);
        }
        for(int i:arr2)
        {
            set.add(i);
        }
        System.out.println(set);
    }
    
}
