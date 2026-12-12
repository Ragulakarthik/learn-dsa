class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> li=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] ch=strs[i].toLowerCase().toCharArray();
            Arrays.sort(ch);
            String s= new String(ch);
            map.putIfAbsent(s,new ArrayList<>());
            map.get(s).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}
