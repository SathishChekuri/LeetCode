class Solution {
    public int trap(int[] height) {
       int sum=0;
       int l=0,r=height.length-1;
       int lmax=l,rmax=r;
       while(l<r){
        if(height[l]<=height[r]){
            if(height[l]>height[lmax]){
                lmax=l;
            }
            else{
                sum+=height[lmax]-height[l];
            }
            l++;
        }
        else{
            if(height[r]>height[rmax]){
                rmax=r;
            }
            else{
                sum+=height[rmax]-height[r];
            }
            r--;
        }
       }
       return sum;
    }
}