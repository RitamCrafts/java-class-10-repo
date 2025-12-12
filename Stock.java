import java.util.ArrayList;
import java.util.List;

class Stock {
    private String symbol;
    private double[] prices;

    public Stock(String symbol, double[] prices) {
        this.symbol = symbol;
        this.prices = prices;
    }

    public String getSymbol() {
        return symbol;
    }

    public double[] getPrices() {
        return prices;
    }

    public double calculateGrowthRate() {
        int n = prices.length;
        double initialPrice = prices[0];
        double finalPrice = prices[n - 1];
        return (finalPrice - initialPrice) / initialPrice * 100.0;
    }
}

public class GrowingStockMarket {
    public static void main(String[] args) {
        // Stock data (sample data)
        Stock stock1 = new Stock("AAPL", new double[]{150.0, 160.0, 180.0, 200.0, 220.0});
        Stock stock2 = new Stock("GOOGL", new double[]{1000.0, 1050.0, 1100.0, 1200.0, 1300.0});
        Stock stock3 = new Stock("AMZN", new double[]{1800.0, 1900.0, 2000.0, 2100.0, 2200.0});

        // List of stocks
        List<Stock> stocks = new ArrayList<>();
        stocks.add(stock1);
        stocks.add(stock2);
        stocks.add(stock3);

        // Finding growing stocks
        System.out.println("Growing Stocks:");
        for (Stock stock : stocks) {
            double growthRate = stock.calculateGrowthRate();
            if (growthRate > 0.0) {
                System.out.println(stock.getSymbol() + ": " + growthRate + "%");
            }
        }
    }
}