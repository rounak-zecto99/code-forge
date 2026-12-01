class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long start = 1;
        long end = 2000_000_000;

        while (start < end) {
            long mid = start + (end - start) / 2;

            if (count(mid, a, b, c) < n) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }
        return (int) start;
    }

    public long count(long num, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        return(long) num / a + num /b + num /c - num/ab - num/bc - num /ac + num /abc;
    }

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return a * b / gcd(a, b);
    }
}