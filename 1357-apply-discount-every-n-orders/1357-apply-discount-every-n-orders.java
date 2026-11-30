class Cashier {
HashMap<Integer,Integer> p;
int counter;
int n;
int discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        p = new HashMap<>();
        counter = 0;
        this.n = n;
        this.discount = discount;

        for(int i=0; i < products.length; i++){
            p.put(products[i],prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0d;

        for(int i=0; i < product.length; i++){
            bill += (double) p.get(product[i]) * amount[i];
        }

        if(++counter % n == 0){
           bill = bill * (100 - discount) / 100.00;
        }
        return round(bill);
    }

    public double round(double x) {
        return Math.round(x * 100_000) / 100_000.00;
    }
}
