class Solution {
    public boolean validPalindrome(String s) {
        return checkPalindrome(s, 0, s.length() -1, false);
    }

    private boolean checkPalindrome(String  s, int start, int end, boolean deleted){
       while(start <= end){
            if(s.charAt(start) != s.charAt(end)){
                if(!deleted){
                    return checkPalindrome(s, start + 1, end, true) || checkPalindrome(s, start, end -1,  true);
                }
                return false;
            }
            start ++;
            end--;
        }
        return true;
    }
}