class Solution {
    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;
        int index=minElementIndex(left,right,nums);
        if(index!=0){
            int ans1=findTargetIndex(0,index-1,target,nums);
            int ans2=findTargetIndex(index,nums.length-1,target,nums);
            return Math.max(ans1,ans2);
        }
        return findTargetIndex(left,right,target,nums);
    }
    public int findTargetIndex(int left,int right,int target,int[] nums){
        while(left<=right){
            int mid=(left+right)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]>target){
                right=mid-1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }
        }
        return -1;
    }
    public int minElementIndex(int left,int right,int[] nums){
        while(left<right){
            int mid=(left+right)/2;
            if(nums[mid]>=nums[right]){
                left=mid+1;
            }
            else if(nums[mid]<nums[right]){
                right=mid;
            }
        }
        return left;
    }
}
