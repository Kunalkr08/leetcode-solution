class Cashier {
    int count;
    int n;
    int discount;
    HashMap<Integer, Integer> mp = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.count = 1;
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            mp.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double ans = 0;
        for (int i = 0; i < product.length; i++) {
            ans += (double)(mp.get(product[i]) * amount[i]);
        }

        if (count % n == 0) {
            ans = ((ans) * (100 - discount)) / 100;
        }
        count++;
        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */