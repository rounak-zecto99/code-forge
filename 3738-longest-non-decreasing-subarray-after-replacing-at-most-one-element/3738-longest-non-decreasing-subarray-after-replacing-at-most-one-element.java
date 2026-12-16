
class Solution {

    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int low = 1, high = n;
        int ans = 1;

        int[] pref = new int[n + 1];
        int[] nextBad = new int[n + 1];

        // Build prefix count of decreasing pairs
        for (int i = 0; i < n; i++) {
            pref[i + 1] = pref[i];

            if (i < n - 1 && nums[i] > nums[i + 1]) {
                pref[i + 1]++;
            }
        }

        // Build next decreasing pair lookup
        nextBad[n] = n;

        for (int i = n - 1; i >= 0; i--) {
            nextBad[i] = nextBad[i + 1];

            if (i < n - 1 && nums[i] > nums[i + 1]) {
                nextBad[i] = i;
            }
        }

        // Binary Search on answer
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (check(nums, mid, pref, nextBad)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    boolean check(int[] nums, int k, int[] pref, int[] nextBad) {
        int n = nums.length;

        for (int l = 0; l + k <= n; l++) {
            int r = l + k - 1;

            int count = pref[r] - pref[l];

            if (count == 0) {
                return true;
            }

            if (count > 1) {
                continue;
            }

            int i = nextBad[l];

            // Replace nums[i]
            if (i == l || nums[i - 1] <= nums[i + 1]) {
                return true;
            }

            // Replace nums[i + 1]
            if (i + 1 == r || nums[i] <= nums[i + 2]) {
                return true;
            }
        }

        return false;
    }
}
