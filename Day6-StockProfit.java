import java.util.Scanner;

public class StockProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] price = new int[6];

        System.out.println("Enter 6 daily stock prices:");

        for (int i = 0; i < 6; i++) {
            price[i] = sc.nextInt();
        }

        int minPrice = price[0];
        int bestProfit = 0;

        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < 6; i++) {

            int profit = price[i] - minPrice;

            if (profit > bestProfit) {
                bestProfit = profit;
                buyPrice = minPrice;
                sellPrice = price[i];
            }

            if (price[i] < minPrice) {
                minPrice = price[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + bestProfit +
                " (Buy @ Rs " + buyPrice +
                ", Sell @ Rs " + sellPrice + ")");

        sc.close();
    }
}
