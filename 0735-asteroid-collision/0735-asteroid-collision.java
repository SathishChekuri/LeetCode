class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i: asteroids){
            boolean add=true;
            while(i<0 && !st.isEmpty() && st.peek() > 0){
                if(st.peek() > Math.abs(i)){
                    add= false;
                    break;
                }
                else if(st.peek() == Math.abs(i)){
                    st.pop();
                    add = false;
                    break;
                }
                else{
                    st.pop();
                    continue;
                }
            } 
           if(add) st.push(i);
        }
        int []ans = new int[st.size()];
        int i=ans.length-1;
        while(i>=0) ans[i--] = st.pop();
        return ans;
    }
}