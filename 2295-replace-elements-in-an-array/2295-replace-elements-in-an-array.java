class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        int [] hash = new int[100_0001];

        for(int i = 0; i< nums.length; i++){
            hash[nums[i]] = i+1;
        }

        for(int [] op : operations){
            int old = op[0];
            int rep = op[1];

            int pos = hash[old];

            hash[old] = 0;

            hash[rep] = pos;
        }

        for(int k = 0; k <= 1000_000; k++){

            if(hash[k] == 0){
                continue;
            }

            int idx = hash[k] - 1;

            nums[idx] = k;
        }
        return nums;
    }
}