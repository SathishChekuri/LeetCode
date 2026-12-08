class Solution {
    public int minimumAverageDifference(int[] nums) {
        long prf_sum[]=new long[nums.length];
        for(int i=0;i<nums.length;i++){
            prf_sum[i]=nums[i]+((i==0)?0:prf_sum[i-1]);
        }
        long mn=Long.MAX_VALUE;
        int ind=-1;
        for(int i=0;i<nums.length;i++){
            long value=prf_sum[i]/(i+1)-((nums.length-i-1==0)?0:(prf_sum[nums.length-1]-prf_sum[i])/(nums.length-i-1));
            if(Math.abs(value)<mn){
                ind=i;
                mn=Math.abs(value);
            }
        }
        return ind;
    }
}