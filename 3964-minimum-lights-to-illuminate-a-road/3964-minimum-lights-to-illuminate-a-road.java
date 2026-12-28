class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int bulb[]=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]==0) continue;
            int l=Math.max(0,i-lights[i]);
            int r=Math.min(n-1,i+lights[i]);
            bulb[l]++;
            bulb[r+1]--;
        }
        boolean visible[]=new boolean[n];
        int active=0;
        for(int i=0;i<n;i++){
            active+=bulb[i];
            visible[i]=active>0;
        }
        int c=0;
        for(int i=0;i<n;i++){
            if(!visible[i]){
                c++;
                i+=2;
            }
        }
        return c;
    }
}