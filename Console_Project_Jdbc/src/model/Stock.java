package model;

public class Stock {
    private String stockName;
    private int quantity;
    private double buyPrice;
    private double currentPrice;
    private double alertPrice;
    private boolean alerted = false;

    public Stock(String stockName, int quantity, double buyPrice, double currentPrice, double alertPrice) {
        this.stockName = stockName;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.currentPrice = currentPrice;
        this.alertPrice = alertPrice;
    }

    public String getStockName() { return stockName; }
    public int getQuantity() { return quantity; }
    public double getBuyPrice() { return buyPrice; }
    public double getCurrentPrice() { return currentPrice; }
    public double getAlertPrice() { return alertPrice; }
    public boolean isAlerted() { return alerted; }

    public void setQuantity(int q) { this.quantity = q; }
    public void setBuyPrice(double p) { this.buyPrice = p; }
    public void setCurrentPrice(double p) { this.currentPrice = p; }
    public void setAlertPrice(double p) { this.alertPrice = p; }
    public void setAlerted(boolean a) { this.alerted = a; }

    public double getInvestment() {
        return buyPrice * quantity;
    }

    public double getProfitLoss() {
        return (currentPrice - buyPrice) * quantity;
    }
}
