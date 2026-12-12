class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> li=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] ch=strs[i].toLowerCase().toCharArray();
            Arrays.sort(ch);
            String s= new String(ch);
            if(map.containsKey(s)){
                map.get(s).add(strs[i]);
            }
            else{
                List<String> l=new ArrayList<>();
                l.add(strs[i]);
                map.put(s,l);
            }
        }
        for(Map.Entry<String,List<String>> entry :map.entrySet()){
            li.add(entry.getValue());
        }
        return li;
    }
}
