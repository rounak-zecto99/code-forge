class Solution {
    public long maxDifference(int[] nums) {
        int n = nums.length;

        long next1 = 0; // dp[i+1]
        long next2 = 0; // dp[i+2]

        for (int i = n - 1; i >= 0; i--) {

            long sum = nums[i];

            // Take one element
            long one = (sum % 3 == 0)
                    ? sum - next1
                    : sum + next1;

            long two = Long.MIN_VALUE;

            // Take two elements
            if (i + 1 < n) {
                sum += nums[i + 1];

                two = (sum % 3 == 0)
                        ? sum - next2
                        : sum + next2;
            }

            long curr = Math.max(one, two);

            next2 = next1;
            next1 = curr;
        }

        return next1;
    }
}