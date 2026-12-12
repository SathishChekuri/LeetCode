class Solution {
    public long maxProduct(int[] nums) {
        int mx1=0,mx2=0;
        for(int i:nums){
            int x=Math.abs(i);
            if(x>mx1){
                mx2=mx1;
                mx1=x;
            }
            else if(x>mx2) mx2=x;
        }
       return (long)mx1*mx2*100000L;

    }
}