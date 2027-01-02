class Solution {
    public int secondHighest(String s) {
        int mx1=-1,mx2=-1;
        for(char c:s.toCharArray()){
            if(c>='0' && c<='9'){
                int d=c-'0';
                if(mx1<=d){
                    if(mx1!=d) mx2=mx1;
                    mx1=d;
                }
                else if(d>mx2)  mx2=d;
            }
        }
        return mx2;
    }
}