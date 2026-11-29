impl Solution {
    pub fn maximum_sale_items(mut items: Vec<Vec<i32>>, budget: i32) -> i32 {
        let n = items.len();

        let mut max_factor = 0usize;
        let mut min_price = i64::MAX;

        for item in &items {
            max_factor = max_factor.max(item[0] as usize);
            min_price = min_price.min(item[1] as i64);
        }

        let mut freq = vec![0i64; max_factor + 1];

        for item in &items {
            freq[item[0] as usize] += 1;
        }

        let mut gain = vec![0i64; max_factor + 1];

        for f in 1..=max_factor {
            let mut mul = f;

            while mul <= max_factor {
                gain[f] += freq[mul];
                mul += f;
            }

            gain[f] -= 1; // Remove self
        }

        // Sort by ascending price
        items.sort_unstable_by_key(|item| item[1]);

        let mut remaining = budget as i64;
        let mut ans = 0i64;

        for item in &items {
            let factor = item[0] as usize;
            let price = item[1] as i64;

            if price > 2 * min_price {
                break;
            }

            let c = gain[factor].min(remaining / price);

            ans += 2 * c;
            remaining -= price * c;
        }

        // Buy ordinary copies using remaining budget
        ans += remaining / min_price;

        ans as i32
    }
}
