class Solution {
    public String replaceDigits(String s) {
        int n = s.length();

        char []ch = s.toCharArray();

        for(int i =0; i < n; i++){
            char curr = ch[i];

            if(Character.isDigit(curr)){
                char a = (char) (ch[i-1] + (ch[i] - '0'));
                ch[i] = a;
            }
        }
        return new String(ch);
    }
}