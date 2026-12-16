import java.util.List;
import java.util.Locale;

public class BudgetPurchase {
    static List<Double> prices = BudgetCheck.prices;


    public static void main(String[] args) {
        double budget = 500.00;
        double totalPrice = 0;
        int count = 0;
        for (int i = 0; i < prices.size(); i++) {
            if (totalPrice + prices.get(i) > budget)
                break;
            totalPrice += prices.get(i);
            count++;

        }
        System.out.printf(Locale.US, "Куплено: %d товара на сумму: %.2f%n", count, totalPrice);
        System.out.printf(Locale.US, "Остаток бюджета: %.2f%n", budget - totalPrice);
        System.out.printf(Locale.US, "Не куплено: %d товара%n", prices.size() - count);

    }
}
