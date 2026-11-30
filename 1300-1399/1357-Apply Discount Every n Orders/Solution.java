
import java.util.HashMap;
import java.util.Map;

//Approach-1 (Hash Map + Customer Counter)
//T.C: O(P) constructor, O(K) per getBill (expected)
//S.C: O(P)

class Cashier {
    private final int n;
    private final int discount;
    private int customerCount;
    private final Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) priceMap.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
}


//Approach-2 (Direct Addressing + Customer Counter)
//T.C: O(201 + P) constructor, O(K) per getBill
//S.C: O(201) = O(1) under given constraints

class Cashier2 {
    private final int n;
    private final int discount;
    private int customerCount;
    private final int[] price;

    public Cashier2(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.price = new int[201];

        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) price[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
}
