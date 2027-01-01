/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0,r=n,ans=-1;
        while(l<=r){
            int md=l+(r-l)/2;
            if(isBadVersion(md)){
                ans=md;
                r=md-1;
            }
            else l=md+1;;
        }
        return ans;
    }
}