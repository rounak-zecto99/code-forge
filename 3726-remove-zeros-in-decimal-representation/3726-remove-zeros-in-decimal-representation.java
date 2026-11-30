class Solution {
    public long removeZeros(long n) {
        long mask = (long) 1e15;
        long ans = 0;

        while (mask > 0) {
            long num = n / mask;
            long digit = num % 10;
            mask = mask / 10;

            if (digit == 0) {
                continue;
            }

            ans = ans * 10 + digit;
        }
        return ans;
    }
}