class Cashier {
    int n,discount;
    Map<Integer,Integer> map=new HashMap<>();
    int i;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.i=1;
        this.discount=discount;
        for(int j=0;j<prices.length;j++){
            map.put(products[j],prices[j]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill=0;
        for(int j=0;j<amount.length;j++){
            bill+=(1.0*amount[j]*map.get(product[j]));
        }
        return (i++)%n==0?(bill*(100-discount)/100):bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */