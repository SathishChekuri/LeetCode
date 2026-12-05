class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int []ar = new int[2 * n];
        for(int i=0;i<n;i++){
            ar[i] = nums[i];
            ar[n+i] = nums[i];
        }
        int ans[]=new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=ar.length -1; i>=0; i--){
            while(!st.isEmpty() && st.peek() <= ar[i]) st.pop();
            if(i<n){
                if(st.isEmpty()) ans[i]=-1;
                else ans[i]=st.peek();
            }
            st.push(ar[i]);
        }
       return ans;
    }
}