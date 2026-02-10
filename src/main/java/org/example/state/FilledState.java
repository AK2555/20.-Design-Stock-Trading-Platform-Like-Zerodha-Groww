package org.example.state;

import org.example.models.Order;

public class FilledState implements OrderState{
    @Override
    public void handle(Order order) {
       // System.out.println("Order is already filled");
    }

    @Override
    public void cancel(Order order) {
      //  System.out.println("Cannot cancel filled order");
    }
}
