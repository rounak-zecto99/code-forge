class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int [] pref = new int [n];
        int [] suff = new int [n];

        pref[0] = 1;

        for(int i = 1; i < n; i++){
            pref[i] = 1;

            if(nums[i] >= nums[i-1]){
                pref[i] += pref[i-1];
            }
        }

        suff[n-1] = 1;

        for(int i = n-2; i >= 0; i--){
            suff[i] = 1;

            if(nums[i] <= nums[i+1]){
                suff[i] += suff[i+1];
            }
        }

        int max = Math.max(pref[n-1] , suff[0]);

        for(int i = 0; i < n; i++){

            int left = i == 0 ? 0 : pref[i - 1];
            int right = i == n-1 ? 0 : suff[i+ 1];

            if( i> 0 && i < n-1 && nums[i-1] <= nums[i+1]){
                max = Math.max(max , left + right + 1);
            }
            else{
                max = Math.max(max, Math.max(left + 1, right + 1));
            }
        }

        // System.out.println(Arrays.toString(pref));
        // System.out.println(Arrays.toString(suff));

        return max;

    }
}