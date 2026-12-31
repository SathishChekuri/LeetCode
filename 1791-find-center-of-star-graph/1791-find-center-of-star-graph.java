class Solution {
    public int findCenter(int[][] edges) {
        if(edges.length==0) return -1;
        int a[]=edges[0],b[]=edges[1];
        for(int i:a){
            for(int j:b){
                if(i==j) return i;
            }
        }
        return -1;
    }
}