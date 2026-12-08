class Solution {
    public boolean isPalindrome(String t) {
        String s= t.toUpperCase();
        int left=0,right=s.length()-1;
        while(left<right){
            if(isNotAlpha(s.charAt(left)) || isNotAlpha(s.charAt(right))){
                if(isNotAlpha(s.charAt(left))){
                    left++;
                }
                if(isNotAlpha(s.charAt(right))){
                    right--;
                }
                continue;
            }
            else if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    private boolean isNotAlpha(char ch){
        //48-57 ==> 0->10
        //65-90 ==> A->Z
        //97-122 ==> a->z
        if((ch>='A' && ch<='Z') || (ch>='0' && ch<='9')){
            return false;
        }
        return true;
    }
}
