class Solution {
    public int minDeletion(String s, int k) {
     int frq[]=new int[26];
     for(char c: s.toCharArray()){
        frq[c-'a']++;
     }   
     Arrays.sort(frq);
     System.out.println(Arrays.toString(frq));
     int mn=0;
     for(int i=25;i>=0;i--){
        int cnt=frq[i];
        if(cnt>0){
            if(k==0) mn+=cnt;
            else {
                k--;
            }
            
        }
     }
     return mn;
    }
}
//[0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1]