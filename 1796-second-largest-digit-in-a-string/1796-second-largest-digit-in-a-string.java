class Solution {
    public int secondHighest(String s) {
        int num = 0;

        for (char ch : s.toCharArray()) {
            int cur = ch - '0';

            if (cur >= 0 && cur <= 9) {
                num = num | (1 << (9 - cur));
            }
        }

        boolean largest = true;

        for (int i = 9; i >= 0; i--) {
            int cur = num & 1;

            if (cur == 1) {
                if (!largest)
                    return i;

                else
                    largest = false;
            }
            num >>= 1;
        }
        return -1;
    }
}