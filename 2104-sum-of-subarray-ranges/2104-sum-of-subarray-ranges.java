class Solution {
    public long subArrayRanges(int[] nums) {
        int pse[]=find_pse(nums);
        int pge[]=find_pge(nums);
        int nse[]=find_nse(nums);
        int nge[]=find_nge(nums);
        long sum=0,n=nums.length;
        for(int i=0;i<n;i++){
            long max=(i-pge[i])*(long)nums[i];
            max*=(nge[i]-i);
            long min=(i-pse[i])*(long)nums[i];
            min*=(nse[i]-i);
            sum+=(max-min);
        }
        return sum;
    }
    int [] find_pse(int [] nums){
        int ans[]=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]) st.pop();
            if(st.isEmpty()) ans[i]=-1;
            else ans[i]=st.peek();
            st.push(i);
        }
        return ans;
    }
    int [] find_nse(int [] nums){
        int ans[]=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1 ;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]) st.pop();
            if(st.isEmpty()) ans[i]=nums.length;
            else ans[i]=st.peek();
            st.push(i);
        }
        return ans;
    }
    int [] find_pge(int [] nums){
        int ans[]=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()] < nums[i]) st.pop();
            if(st.isEmpty()) ans[i]=-1;
            else ans[i]=st.peek();
            st.push(i);
        }
        return ans;
    }
    int [] find_nge(int [] nums){
        int ans[]=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]) st.pop();
            if(st.isEmpty()) ans[i]=nums.length;
            else ans[i]=st.peek();
            st.push(i);
        }
        return ans;
    }
}