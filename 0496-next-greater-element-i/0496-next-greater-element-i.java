class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[]=new int[nums1.length];
        int n2[]= new int[nums2.length];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums2.length;i++){
            map.put(nums2[i],i);
        }
        Stack<Integer> st=new Stack<>();
        for(int i= nums2.length-1; i>=0; i--){
            while(!st.isEmpty() && st.peek() <= nums2[i]) st.pop();
            if(st.isEmpty()) n2[i] =-1;
            else n2[i] = st.peek();
            st.push(nums2[i]);
        }
        System.out.println(Arrays.toString(nums2));
        for(int i=0;i<nums1.length;i++){
            ans[i]=n2[ map.get(nums1[i]) ];
        }
        return ans;
    }
}