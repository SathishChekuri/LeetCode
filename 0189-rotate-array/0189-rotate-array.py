class Solution(object):
    def rotate(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: None Do not return anything, modify nums in-place instead.
        """
        k=k%len(nums)
        self.rot(nums,0,len(nums)-k-1)
        self.rot(nums,len(nums)-k,len(nums)-1)
        self.rot(nums,0,len(nums)-1)
    def rot(self,nums,i,j):
        while (i<j):
            nums[i],nums[j]=nums[j],nums[i]
            i+=1
            j-=1
        return 