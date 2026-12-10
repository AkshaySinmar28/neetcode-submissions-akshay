class Solution {
    public boolean isPalindrome(String s) {
        var left =0;
        var right =s.length() - 1;
        while(left < right) {
            var leftChar = s.charAt(left);
            if(!Character.isLetterOrDigit(leftChar)) {
                left++;
                continue;
            }
            var rightChar = s.charAt(right);
            if(!Character.isLetterOrDigit(rightChar)) {
                right--;
                continue;
            }
            if(Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
