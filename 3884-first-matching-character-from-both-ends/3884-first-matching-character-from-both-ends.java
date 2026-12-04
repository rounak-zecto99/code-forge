class Solution {
    public int firstMatchingIndex(String s) {
        return helper(s,0);
    }
    public int helper(String s, int index){
        int n = s.length();

        if(index == n - index - 1){
            return index;
        }
        if(index > n - index - 1){
            return -1;
        }
        return s.charAt(index) == s.charAt(n - index - 1) ? index : helper(s, index + 1);
    }
}