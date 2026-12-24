import java.util.Scanner;

public class StockBestProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minPrice = prices[0];
        int bestProfit = 0;
        int buyPrice = prices[0];
        int sellPrice = prices[0];

        for (int i = 1; i < n; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else {
                int currentProfit = prices[i] - minPrice;
                if (currentProfit > bestProfit) {
                    bestProfit = currentProfit;
                    buyPrice = minPrice;
                    sellPrice = prices[i];
                }
            }
        }

        if (bestProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + bestProfit + " (Buy @ Rs " + buyPrice + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }

        sc.close();
    }
}