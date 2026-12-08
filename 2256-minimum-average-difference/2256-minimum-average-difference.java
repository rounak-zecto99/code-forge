class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        
        long total = 0;

        for(int i=0; i < n; i++){
            total += nums[i];
        }

        int bestIndex = 0;
        long min = Long.MAX_VALUE;

        long preSum = 0;

        for (int i = 0; i < n; i++) {
            preSum += nums[i];

            long avgPresum = preSum / (i + 1);

            long sufSum = (total - preSum) / Math.max(1,(n - i - 1));

            if (Math.abs(sufSum - avgPresum) < min) {
                min = Math.abs(sufSum - avgPresum);
                if(min == 0){
                    return i;
                }
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}