class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        int pge[]=new int[n];
        int nge[]=new int[n];
        int nse[]=new int[n];
        int pse[]=new int[n];
        findPge(pge,nums);
        findPse(pse,nums);
        findNge(nge,nums);
        findNse(nse,nums);
        long sum=0;
        for(int i=0;i<n;i++){
            long mx=(long)(i-pge[i])*(nge[i]-i)*nums[i];
            long mn=(long)(i-pse[i])*(nse[i]-i)*nums[i];
            sum+=mx-mn;
        }
        return sum;

    }
    void findPge(int []pge,int [] nums){
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<nums.length;i++){
         while(!st.isEmpty() && nums[st.peek()]<nums[i]) st.pop();
            if(st.isEmpty()) pge[i]=-1;
            else pge[i]=st.peek();
            st.push(i);
        }
    }
    void findPse(int []pse,int [] nums){
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[st.peek()]>nums[i]) st.pop();
            if(st.isEmpty()) pse[i]=-1;
            else pse[i]=st.peek();
            st.push(i);
        }
    }
    void findNge(int []nge,int [] nums){
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]<=nums[i]) st.pop();
            if(st.isEmpty()) nge[i]=nums.length;
            else nge[i]=st.peek();
            st.push(i);
        }
    }
    void findNse(int []nse,int [] nums){
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
            if(st.isEmpty()) nse[i]=nums.length;
            else nse[i]=st.peek();
            st.push(i);
        }
    }
}