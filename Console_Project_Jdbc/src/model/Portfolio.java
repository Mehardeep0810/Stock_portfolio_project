package model;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private final String username;
    private final List<Stock> holdings = new ArrayList<>();

    public Portfolio(String username) {
        this.username = username;
    }

    public String getUsername() { return username; }
    public List<Stock> getHoldings() { return holdings; }

    public void addStock(Stock s) { holdings.add(s); }

    public Stock findStockByName(String name) {
        for (Stock s : holdings) {
            if (s.getStockName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    public boolean removeStockByName(String name) {
        Stock s = findStockByName(name);
        if (s != null) {
            holdings.remove(s);
            return true;
        }
        return false;
    }
}
