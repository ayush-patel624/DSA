class Cashier {

    int c;
    int n;
    int discount;
    int [] products;
    int [] prices;

    HashMap<Integer,Integer> map ;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.products=products;
        this.prices=prices;
        this.c=1;

        this.map = new HashMap<>();

        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill=0;
        for(int i=0;i<product.length;i++){
            bill += amount[i]*map.get(product[i]);
        }
        System.out.println(bill);
        if(c%n==0){
            c++;
            bill = bill * (100.0 - discount) / 100;
            return bill;
        }else{
            c++;
            return bill;
        }
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */