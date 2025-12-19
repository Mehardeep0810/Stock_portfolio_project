package services;

import model.Portfolio;
import model.Stock;

/**
 * Checks alerts in background and prints messages when current price crosses alert price.
 */
public class AlertService implements Runnable {
    private final Portfolio portfolio;
    private volatile boolean running = true;

    public AlertService(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    @Override
    public void run() {
        try {
            while (running) {
                synchronized (portfolio) {
                    for (Stock s : portfolio.getHoldings()) {
                        double current = s.getCurrentPrice();
                        double alert = s.getAlertPrice();

                        if (alert > 0) {
                            // Trigger alert only when current price >= alert price
                            if (!s.isAlerted() && current >= alert) {
                                System.out.printf("ALERT: %s current price %.2f crossed alert %.2f%n",
                                        s.getStockName(), current, alert);
                                s.setAlerted(true);
                            }
                            // Reset alert flag if price drops below alert
                            else if (s.isAlerted() && current < alert) {
                                s.setAlerted(false);
                            }
                        }
                    }
                }
                Thread.sleep(3000); // check every 3 seconds
            }
        } catch (InterruptedException e) {
            // thread interrupted — exit gracefully
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        running = false;
    }
}
