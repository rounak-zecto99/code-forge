class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {

        boolean[] ansQ = new boolean[101];
        boolean[] ansW = new boolean[101];

        boolean[] added = new boolean[101];

        List<Integer> ans = new ArrayList<>();

        for (int nums : nums1) {
            ansQ[nums] = true;
        }

        for (int nums : nums2) {
            if (!added[nums] && ansQ[nums]) {
                added[nums] = true;
                ans.add(nums);
            }
            ansW[nums] = true;
        }

        System.out.println(ans);

        for (int nums : nums3) {
            if(!added[nums] && (ansQ[nums] || ansW[nums])){
                added[nums] = true;
                ans.add(nums);
            }
        }
        return ans;
    }
}