package Nov2026.DSA;

import java.util.HashMap;
import java.util.Map;

public class ApplyDiscoutOnNOrders{
private int n;
private int discount;
private int count =0;

private Map<Integer, Integer> priceMap;
public ApplyDiscoutOnNOrders(int n, int discount, int[] products, int[] prices){
    this.n=n;
    this.discount=discount;
    priceMap = new HashMap<>();

    for(int i=0;i<products.length;i++){
        priceMap.put(products[i], prices[i]);
    }
}

public double getBill(int[] product, int[] amount){
    count++;
    double total =0;

    for(int i=0;i<product.length;i++){
        total += priceMap.get(product[i]) * amount[i];
    }
    if(count % n ==0){
        total -= total * discount / 100.0;
    }
    return total;
}

    public static void main(String[] args){
        int n = 3;
        int discount = 50;

        int[] products = {1, 2, 3};
        int[] prices = {100, 200, 300};

        ApplyDiscoutOnNOrders cashier = new ApplyDiscoutOnNOrders(n, discount, products, prices);

        System.out.println(cashier.getBill(
            new int[]{1}, new int[]{2}
        ));

        System.out.println(cashier.getBill(
            new int[]{2}, new int[]{1}
        ));

        System.out.println(cashier.getBill(
            new int[]{3}, new int[]{2}
        ));

    }
}
