package org.example.observer;

import org.example.models.Stock;

public interface StockObserver {
    void onPriceUpdate(Stock stock);
}
