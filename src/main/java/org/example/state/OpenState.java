package org.example.state;

import org.example.enums.OrderStatus;
import org.example.models.Order;

public class OpenState implements OrderState{

    @Override
    public void handle(Order order) {
        order.setStatus(OrderStatus.FILLED);
        order.setCurrentState(new FilledState());
      // System.out.println("Order is in open state and waiting for execution");
    }

    @Override
    public void cancel(Order order) {
      order.setStatus(OrderStatus.REJECTED);
      order.setCurrentState(new CancelledState());
    //  System.out.println("Order with OrderId"+order.getOrderId()+"is Cancelled");
    }
}
