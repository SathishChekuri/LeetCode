class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int m=s.length(),n=t.length();
       int i1=0,i0=0,j=0;
       while(i1<m && j<n){
        char c=t.charAt(j);
        if(c==s.charAt(i1)) i1++;
        i1=Math.max(i0+1,i1);
        if(c==s.charAt(i0)) i0++;
        j++;
       }
       return i1==m;
    }
}