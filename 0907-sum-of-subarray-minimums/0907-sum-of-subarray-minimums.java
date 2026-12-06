class Solution {
    public int sumSubarrayMins(int[] arr) {
        int mod=1000000007;
        int [] pmv=previous_min(arr);
        int [] nmv=next_min(arr);
        long sum=0;
        int n=arr.length;
        for(int i=0;i<n ;i++){
            long count = (1L * (i - pmv[i]) * (nmv[i] - i)) % mod;
            sum = (sum + (count * arr[i]) % mod) % mod;
        }
        return (int)sum;
    }
    int [] previous_min(int [] arr){
        Stack<Integer> st=new Stack<>();
        int [] ans=new int[arr.length];
        for(int i=0;i<arr.length;i++){
             while(!st.isEmpty() && arr[i] < arr[st.peek()] ) st.pop();
             ans[i]=(st.isEmpty())? -1: st.peek();
             st.push(i);
        }
        return ans;
    }
    int [] next_min(int [] arr){
        Stack<Integer> st=new Stack<>();
        int [] ans=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
             while(!st.isEmpty() && arr[i] <= arr[st.peek()]) st.pop();
             ans[i]=(st.isEmpty())? arr.length: st.peek();
             st.push(i);
        }
        return ans;
    }
}