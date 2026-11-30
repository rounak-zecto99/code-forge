class Cashier {
    int[] p;
    int counter;
    int n;
    int discount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        p = new int[2001];
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            p[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) p[product[i]] * amount[i];
        }

        if (++counter % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return round(bill);
    }

    public double round(double x) {
        return Math.round(x * 100_000) / 100_000.0;
    }
}