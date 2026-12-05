class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length()==0){
            return 0;
        }
        if(s.length()==1){
            return 1;
        }
        List<Character> li=new ArrayList<>();
        li.add(s.charAt(0));
        int max=1;

        for(int i=1;i<s.length();i++){
            if(li.contains(s.charAt(i))){
                while(li.get(0)!=s.charAt(i)){
                    li.remove(0);
                }
                li.remove(0);
            }
            li.add(s.charAt(i));
            max=Math.max(max,li.size());
        }
        return max;
    }
}
