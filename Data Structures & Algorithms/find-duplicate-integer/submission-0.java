class Solution {
    public int findDuplicate(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num :nums){
            if(map.get(num)!=null){
                return num;
            }
            map.put(num,1);
        }
        return -1;
    }
}
