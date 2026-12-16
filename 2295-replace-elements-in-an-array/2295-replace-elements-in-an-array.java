class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i< nums.length; i++){
            map.put(nums[i],i);
        }

        for(int [] op : operations){
            int old = op[0];
            int rep = op[1];

            int pos = map.get(old);

            map.remove(old);

            map.put(rep,pos);
        }

        int [] ans = new int[nums.length];

        for(int k : map.keySet()){
            int idx = map.get(k);

            ans[idx] = k;
        }
        return ans;
    }
}