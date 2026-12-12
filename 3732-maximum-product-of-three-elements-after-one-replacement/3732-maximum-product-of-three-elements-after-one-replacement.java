class Solution {
    public long maxProduct(int[] nums) {

        long maxA = Integer.MIN_VALUE;
        long maxB = Integer.MIN_VALUE;
        long maxC = Integer.MIN_VALUE;

        for (int number : nums) {
            int num = Math.abs(number);

            if (num >= maxA) {
                maxC = maxB;
                maxB = maxA;
                maxA = num;
            } else if (num >= maxB) {
                maxC = maxB;
                maxB = num;
            } else if (num > maxC) {
                maxC = num;
            }
        }
        long a = Math.max(Math.abs(maxA*maxB), Math.max(Math.abs(maxB*maxC), Math.abs(maxC*maxA)));

        long finalA = a < 0 ? a* - 100_000 : a * 100_000;
 
        return finalA;
    }
}