class Solution {
    public String resultingString(String s) {
        int n = s.length();

        char[] stack = new char[n];
        int idx = -1;

        for (int i = 0; i < n; i++) {

            char cur = s.charAt(i);

            if (idx != -1 && Math.abs(stack[idx] - cur) % 24 == 1) {
                idx--;
            } else {
                stack[++idx] = cur;
            }
        }
        StringBuilder sb = new StringBuilder();

        for(int i=0; i <= idx; i++){
            sb.append(stack[i]);
        }

        return sb.toString();
    }
}