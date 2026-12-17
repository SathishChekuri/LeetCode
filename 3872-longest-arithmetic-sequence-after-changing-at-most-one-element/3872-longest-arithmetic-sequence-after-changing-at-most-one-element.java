class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        if(n<=2) return n;

        int diff[]=new int[n-1];
        int r[]=new int[n-1];
        int l[]=new int[n-1];

        Arrays.fill(l,1);
        Arrays.fill(r,1);

        for(int i=0;i<n-1;i++)
            diff[i]=nums[i]-nums[i+1];

        for(int i=1;i<n-1;i++){
            if(diff[i]==diff[i-1])
                l[i]=l[i-1]+1;
        }

        for(int i=n-3;i>=0;i--){
            if(diff[i]==diff[i+1])
                r[i]=r[i+1]+1;
        }

        int mxl=2;

        for(int i=0;i<n;i++){

            // No change
            mxl=Math.max(mxl,l[i<n-1?i:n-2]+1);

            // Extend to left or right
            if(i>=2)
                mxl=Math.max(mxl,l[i-2]+2);

            if(i<n-1)
                mxl=Math.max(mxl,r[i]+2);

            // Change middle element
            if(i>0 && i<n-1){

                int dif=nums[i-1]-nums[i+1];

                if(dif%2==0){
                    int halfdiff=dif/2;
                    int rc=0,lc=0;

                    if(i>=2 && diff[i-2]==halfdiff)
                        lc=l[i-2];

                    if(i+1<n-1 && diff[i+1]==halfdiff)
                        rc=r[i+1];

                    mxl=Math.max(mxl,lc+rc+3);
                }
            }
        }

        return Math.min(mxl,n);
    }
}