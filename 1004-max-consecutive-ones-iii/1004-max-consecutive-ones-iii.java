class Solution {
    public int longestOnes(int[] nums, int k) {
        int c=0;
        int l=0,r=0,mxl=0;
        while(r<nums.length){
            if(nums[r]==0) c++;
            if(c>k){
                if(nums[l]==0) c--;
                l++;
            }
            if(c<=k){
                mxl=Math.max(mxl,r-l+1);
            }
            r++;
        }
        return mxl;
    }
}