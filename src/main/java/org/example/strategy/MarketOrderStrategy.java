package org.example.strategy;

import org.example.models.Order;

public class MarketOrderStrategy implements ExecutionStrategy{
    @Override
    public boolean canExecute(Order order, double marketPrice) {
        return true;
    }
}
