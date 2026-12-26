public class StockPriceBestProfit {
    public static void main(String[] args) {

        int[] prices = {70, 15, 50, 30, 65, 40};

        int minimumPrice = prices[0];
        int bestProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < prices.length; i++) {

            int currentProfit = prices[i] - minimumPrice;

            if (currentProfit > bestProfit) {
                bestProfit = currentProfit;
                buyPrice = minimumPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minimumPrice) {
                minimumPrice = prices[i];
            }
        }

        System.out.println("Best Trade Profit: Rs " + bestProfit
                + " (Buy @ Rs " + buyPrice
                + ", Sell @ Rs " + sellPrice + ")");
    }
}