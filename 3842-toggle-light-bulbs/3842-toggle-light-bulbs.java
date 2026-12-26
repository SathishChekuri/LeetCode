class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int arr[]=new int[101];
        for(int i:bulbs){
            if(arr[i]==0) arr[i]=1;
            else arr[i]=0;
        }
        List<Integer> ar=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1) ar.add(i);
        }
       
        return ar;
    }
}