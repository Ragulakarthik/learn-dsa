class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set=new HashSet<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            int target=nums[i]*-1;
            int left=i+1,right=nums.length-1;
            System.out.println(nums[left]+" "+nums[right]);
            while(left<right){
                if(nums[left]+nums[right]==target){
                    set.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                }
                else if((nums[left]+nums[right])<target){
                    left++;
                }
                else if((nums[left]+nums[right])>target){
                    right--;
                }
            }
        }
        return set.stream().toList();
    }
}
