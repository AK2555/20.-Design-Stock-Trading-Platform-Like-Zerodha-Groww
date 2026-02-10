package org.example.strategy;

import org.example.models.Order;

public interface ExecutionStrategy {
    boolean canExecute(Order order,double marketPrice);
}
