package org.example.state;

import org.example.models.Order;

public interface OrderState {
    void handle(Order order);
    void cancel(Order order);
}
