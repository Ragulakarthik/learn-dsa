class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        HashMap<Integer,List<Integer>> bucket=new HashMap<>();
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(bucket.containsKey(entry.getValue())){
                List<Integer> l=new ArrayList<>(bucket.get(entry.getValue()));
                l.add(entry.getKey());
                bucket.put(entry.getValue(),l);
            }
            else{
                bucket.put(entry.getValue(),Arrays.asList(entry.getKey()));
            }
        }
        List<Integer> li=new ArrayList<>(bucket.keySet());
        li.sort(Collections.reverseOrder());
        int i=0;
        int sum=0;
        List<Integer> ans=new ArrayList<>();
        while(sum!=k){
            List<Integer> elements=bucket.get(li.get(i));
            System.out.println(elements);
            sum+=elements.size();
            ans.addAll(elements);
            i++;
        }
        return ans.stream().mapToInt(Integer::intValue).toArray();
    }
}
