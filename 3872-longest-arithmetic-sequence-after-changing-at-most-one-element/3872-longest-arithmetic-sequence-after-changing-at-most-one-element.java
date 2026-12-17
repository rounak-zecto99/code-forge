class Solution {
    int inf = Integer.MAX_VALUE;

    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        // if mod 2 then we can increase pref and suffix or else only one of those

        int[] pref = new int[n];
        int[] suff = new int[n];

        int prev = inf;

        for (int i = 1; i < n; i++) {

            if (prev == inf || nums[i] - nums[i - 1] == prev) {
                pref[i] = 1 + pref[i - 1];
            } else {
                pref[i] = 1;
            }
            prev = nums[i] - nums[i - 1];
        }

        prev = inf;

        for (int i = n - 2; i >= 0; i--) {

            if (prev == inf || nums[i] - nums[i + 1] == prev) {
                suff[i] = 1 + suff[i + 1];
            } else {
                suff[i] = 1;
            }
            prev = nums[i] - nums[i + 1];
        }
        // System.out.println(Arrays.toString(suff));

        int max = Math.max(pref[n - 1], suff[0]) + 1;

        for (int i = 0; i < n; i++) {
            int left = i == 0 ? 0 : pref[i - 1];
            int right = i == n - 1 ? 0 : suff[i + 1];

            max = Math.max(max, Math.max(left, right) + 2);

            if (i > 0 && i < n - 1) {

                int diff = nums[i + 1] - nums[i - 1];

                if (diff % 2 == 0) {

                    int d = diff >> 1;

                    int l = left;
                    int r = right;

                    if (i >= 2 && nums[i - 1] - nums[i - 2] != d) {
                        l = 0;
                    }

                    if (i + 2 < n && nums[i + 2] - nums[i + 1] != d) {
                        r = 0;
                    }
                    
                    max = Math.max(max, l + r + 3);
                }

            }

        }

        return max;
    }
}