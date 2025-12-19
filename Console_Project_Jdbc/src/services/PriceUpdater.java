package services;

import java.util.List;
import model.Portfolio;
import model.Stock;

/**
 * Simulates periodic price updates for stocks in the portfolio.
 * Saves updated prices back to DB via FileService.
 */
public class PriceUpdater implements Runnable {
    private final Portfolio portfolio;
    private final FileService fileService;
    private volatile boolean running = true;

    public PriceUpdater(Portfolio portfolio, FileService fileService) {
        this.portfolio = portfolio;
        this.fileService = fileService;
    }

    @Override
    public void run() {
        try {
            while (running) {
                List<Stock> holdings = portfolio.getHoldings();
                synchronized (portfolio) {
                    for (Stock s : holdings) {
                        double current = s.getCurrentPrice();
                        // small random walk ±0.5%
                        double change = current * ((Math.random() - 0.5) / 100.0);
                        double newPrice = Math.max(0.01, current + change);
                        s.setCurrentPrice(newPrice);
                    }
                    // persist updated prices
                    fileService.savePortfolio(portfolio.getUsername(), portfolio.getHoldings());
                }
                Thread.sleep(5000); // update every 5 seconds
            }
        } catch (InterruptedException e) {
            // thread interrupted - exit gracefully
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        running = false;
    }
}
