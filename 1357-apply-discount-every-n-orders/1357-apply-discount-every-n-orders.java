class Cashier {
    int n,discount;
    int[] products,prices;
    int c=0;
    HashMap<Integer,Integer> hs=new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.products=products;
        this.prices=prices;
        for(int i=0;i<prices.length;i++){
            hs.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        double amt=0;
        for(int i=0;i<product.length;i++){
            amt+=(hs.get(product[i])*amount[i]);
        }
        if(c%n==0) return amt*((double)(100-discount)/100.0);
        return amt;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */