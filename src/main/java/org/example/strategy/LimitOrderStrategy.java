package org.example.strategy;

import org.example.enums.TransactionType;
import org.example.models.Order;

public class LimitOrderStrategy implements ExecutionStrategy{

    private TransactionType type;

    public LimitOrderStrategy(TransactionType type){
        this.type=type;
    }

    @Override
    public boolean canExecute(Order order, double marketPrice) {
        if(type==TransactionType.BUY){
            return marketPrice<=order.getPrice();
        }else{
            return marketPrice>=order.getPrice();
        }
    }
}
