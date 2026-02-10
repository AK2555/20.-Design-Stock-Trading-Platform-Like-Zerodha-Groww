package org.example.state;

import org.example.models.Order;

public class CancelledState implements OrderState{
    @Override
    public void handle(Order order) {
       // System.out.println("Order is Cancelled");
    }

    @Override
    public void cancel(Order order) {
      //  System.out.println("Order is already is in cancelled state");
    }
}
