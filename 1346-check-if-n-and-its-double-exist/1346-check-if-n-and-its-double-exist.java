class Solution {
    public boolean checkIfExist(int[] arr) {
        int[] hash = new int[4001];

        int n = arr.length;

        for (int i : arr) {
            hash[i + 2000]++;
        }

        for (int i = 0; i < n; i++) {

            int val = 2 * arr[i] + 2000;

            if (arr[i] == 0) {
                if (hash[2000] > 1)
                    return true;
                else
                    continue;
            }

            if (hash[val] != 0) {
                // System.out.println(val);
                return true;
            }
        }
        return false;
    }
}