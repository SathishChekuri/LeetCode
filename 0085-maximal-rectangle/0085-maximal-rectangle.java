class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int arr[]=new int[matrix[0].length];
        int res=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]=='0') arr[j]=0;
                else arr[j]+=1;
          }
          res=Math.max(res,largest(arr));
        }
        return res;
    }
    int largest(int [] arr){
        int n=arr.length;
        int stack[]=new int[n+1];
        int top=-1,res=0;
        for(int i=0;i<=n;i++){
            while(top>-1 && (i==n || arr[stack[top]] > arr[i])){
                int val=arr[stack[top--]];
                int left=(top<0)?-1:stack[top];
                res=Math.max(res,val*(i-left-1));
            }
            stack[++top]=i;
        }
        return res;
    }
}