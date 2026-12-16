class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        int [] hash = new int[1_000_001];

        for(int i =0; i < nums.length; i++){
            hash[nums[i]] = i;
        }

        for(int []op : operations){
            int pos = hash[op[0]];

            nums[pos] = op[1];

            hash[op[1]] = pos;
        }
        return nums;
    }
}