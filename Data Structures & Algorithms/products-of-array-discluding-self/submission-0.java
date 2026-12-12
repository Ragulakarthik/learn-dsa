class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans=new int[nums.length];
        if(zeroCount(nums)==1){
            int prod=1;
            int index=-1;
            for(int i=0;i<nums.length;i++){
                if(nums[i]!=0){
                    prod=prod*nums[i];
                    ans[i]=0;
                }
                else{
                    index=i;
                }
            }
            ans[index]=prod;
            return ans;
        }
        else if(zeroCount(nums)>1){
            return ans;
        }
        else{
            int prod=1;
            for(int i=0;i<nums.length;i++){
                prod=prod*nums[i];
            }
            for(int i=0;i<nums.length;i++){
                ans[i]=prod/nums[i];
            }
            return ans;
        }
    }
    public int zeroCount(int[] nums){
        int cnt=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                cnt++;
            }
        }
        return cnt;
    }
}  
