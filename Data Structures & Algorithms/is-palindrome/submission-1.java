class Solution {
    public boolean isPalindrome(String t) {
        String s= t.toUpperCase();
        int left=0,right=s.length()-1;
        while(left<right){
            while(left < s.length() && isNotAlpha(s.charAt(left))){
                left++;
            }
            while(right >= 0 && isNotAlpha(s.charAt(right))){
                right--;
            }
            if(right < 0 || left > s.length()-1){
                return true;
            }
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    private boolean isNotAlpha(char ch){
        if((ch>='A' && ch<='Z') || (ch>='0' && ch<='9')){
            return false;
        }
        return true;
    }
}
