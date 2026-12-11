class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum=0;
        for(int i=0;i<k;i++) sum+=cardPoints[i];
        int mxsum=sum;
        for(int i=0;i<k;i++){
            sum+=cardPoints[cardPoints.length-i-1]-cardPoints[k-i-1];
            mxsum=Math.max(sum,mxsum);
        }
        return mxsum;
    }
}