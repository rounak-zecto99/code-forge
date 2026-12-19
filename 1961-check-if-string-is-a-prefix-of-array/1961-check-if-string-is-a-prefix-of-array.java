class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();

        int i = 0;

        while(i < words.length && sb.length() < n){
            sb.append(words[i]);
            i++;
        }

        return sb.toString().equals(s);
    }
}