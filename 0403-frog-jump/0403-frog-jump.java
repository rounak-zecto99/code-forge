class Solution {
    Map<Integer, Integer> present;
    Boolean [][] dp;
    public boolean canCross(int[] stones) {
        present = new HashMap<>();

        int n = stones.length;

        dp = new Boolean[n][n];

        for(int i = 0; i < n; i++){
            present.put(stones[i] , i);
        }


        if(n == 1){
            return true;
        }

        if(stones[1] != 1){
            return false;
        }

        return helper(stones , 1,1);
    }
    public boolean helper(int[] stones , int stoneIndex , int jump){

        if(stoneIndex == stones.length - 1){
            return true;
        }

        if(dp[stoneIndex][jump] != null){
            return dp[stoneIndex][jump];
        }

        int stone = stones[stoneIndex];

        //back
        boolean back = false;

        if(jump != 1 && present.containsKey(stone + jump - 1)){
            back = helper(stones , present.get(stone + jump - 1) , jump - 1);
        }

        boolean mid = false;

        if(present.containsKey(stone + jump)){
            mid = helper(stones , present.get(stone + jump)  , jump);
        }

        boolean front = false;

        if(present.containsKey(stone + jump + 1)){
            front = helper(stones , present.get(stone + jump + 1) , jump + 1);
        }

        return dp[stoneIndex][jump] = back || mid || front;
    }

}