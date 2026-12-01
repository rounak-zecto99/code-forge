class Solution {
    public List<Long> mergeAdjacent(int[] nums) {
        int n = nums.length;

        List<Long> list = new ArrayList<>();

        for (int num : nums) {
            long a = num;

            while (list.size() != 0 && list.get(list.size() - 1) == a) {
                list.remove(list.size() - 1);
                a = a << 1;
            }
            list.add(a);
        }
        return list;
    }
}