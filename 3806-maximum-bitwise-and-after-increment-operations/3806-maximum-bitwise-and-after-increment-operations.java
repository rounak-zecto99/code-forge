class Solution {
    public int maximumAND(int[] nums, int k, int m) {
        int n = nums.length;
        long cur = 0;

        for(int i = 30; i >= 0; i--){
            long t = cur | (1l << i);

            long [] cost = new long[n];

            for(int j =0 ; j < n; j++){
                cost[j] = getCost(nums[j],t);
            }
            Arrays.sort(cost);

            long c = 0;
            for(int j = 0; j < m; j++){
                c += cost[j];

                if(c > k){
                    break;
                }
            }

            if(c <= k){
                cur = t;
            }
        }
        return (int) cur;
    }
    public long getCost(int x , long t){
        if((x & t) == t){
            return 0;
        }
        long cur = 0;
        for(int i = 30; i >= 0; i--){
            int xBit = x & (1 << i);
            int tBit = (int) t & (1 << i);

            if(tBit != 0 && xBit == 0){
                cur |= t & (1 << i);
                cur |= t & ((1 << i) - 1);

                return cur - x;
            }
            if(xBit != 0){
                cur |= 1l << i;
            }
        }
        return cur - x;
    }
}