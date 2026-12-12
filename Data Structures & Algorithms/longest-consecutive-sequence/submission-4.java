class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Set<Integer> li=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            li.add(nums[i]);
        }
        int max=1;
        for(Integer i:li){
            int cnt=1;
            if(!li.contains(i-1)){
                int value=i;
                while(li.contains(value+1)){
                    cnt++;
                    value++;
                }
                max=Math.max(cnt,max);
            }
        }
        return max;
    }
}
