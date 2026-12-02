class Solution {
    int parent[];
    int rank[];
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
       parent=new int[n];
       rank=new int[n];
       for(int i=0;i<n;i++) parent[i]=i;
       for(int i=0;i<pairs.size();i++){
        int a=pairs.get(i).get(0);
        int b=pairs.get(i).get(1);
        union(a,b);
       }
        HashMap<Integer, ArrayList<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=find(i);
            if(!map.containsKey(root)) map.put(root,new ArrayList<>());
            map.get(root).add(i);
        }
        char ans[]=s.toCharArray();
        for(ArrayList<Integer> ar:map.values()){
            ArrayList<Character> chr=new ArrayList<>();
            for(int i:ar){
                chr.add(s.charAt(i));
            }
            Collections.sort(ar);
            Collections.sort(chr);
            for(int i=0;i<ar.size();i++){
                ans[ar.get(i)]=chr.get(i);
            }
        }
        return new String(ans);
    }
    void union(int i,int j){
        int pi=find(i);
        int pj=find(j);
        if(rank[pi]>rank[pj]) parent[pj]=pi;
        else if(rank[pi]<rank[pj]) parent[pi]=pj;
        else{
             parent[pj]=pi;
             rank[pj]++;
        }
    }
    int find(int i){
       if(parent[i]!=i){
            parent[i]=find(parent[i]);
        }
        return parent[i];
    }
}