
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] gain = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {
            for (int mul = f; mul <= maxFactor; mul += f) {
                gain[f] += freq[mul];
            }
            gain[f]--;
        }

        // Store only useful boosted purchases.
        // Encode price and original item index in a long.
        long[] candidates = new long[n];
        int k = 0;

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            if (gain[factor] > 0 && price < 2L * minPrice) {
                candidates[k++] = (long) price * n + i;
            }
        }

        // Primitive sorting, ordered by price.
        Arrays.sort(candidates, 0, k);

        long remaining = budget;
        long ans = 0;

        for (int j = 0; j < k; j++) {

            int index = (int) (candidates[j] % n);
            int price = (int) (candidates[j] / n);

            if (remaining < price) break;

            int factor = items[index][0];

            long c = Math.min(
                (long) gain[factor],
                remaining / price
            );

            ans += 2L * c;
            remaining -= c * price;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}
