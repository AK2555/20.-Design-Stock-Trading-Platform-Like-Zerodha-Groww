package org.example.command;

import org.example.models.Account;
import org.example.models.Order;
import org.example.models.Stock;
import org.example.strategy.ExecutionStrategy;

public class SellOrderCommand implements OrderCommand{
    private Order order;

    public SellOrderCommand(Order order){
        this.order=order;
    }

    @Override
    public void execute() {
        Account account=order.getUser().getAccount();
        Stock stock=order.getStock();
        if(stock.getPrice()!=0){

        if(account.getPortfolio().containsKey(stock.getName()) && account.getPortfolio().get(stock.getName())>=order.getQuantity()){
            ExecutionStrategy executionStrategy=order.getExecutionStrategy();
            if(executionStrategy.canExecute(order,stock.getPrice())){
                order.getCurrentState().handle(order);
              //  account.getOrders().put(order.getOrderId(),order);
                account.getPortfolio().put(stock.getName(),account.getPortfolio().get(stock.getName())-order.getQuantity());
                if(account.getPortfolio().get(stock.getName())==0){
                    account.getPortfolio().remove(stock.getName());
                }
                account.setBalance(account.getBalance()+(stock.getPrice()* order.getQuantity()));
            }
        }else{
           // account.getOrders().put(order.getOrderId(),order);
            order.getCurrentState().cancel(order);
        }

    }else{
        order.getCurrentState().cancel(order);
    }
        account.getOrders().put(order.getOrderId(),order);
    }

    @Override
    public void tryOpenExecute() {
        Account account=order.getUser().getAccount();
        Stock stock=order.getStock();

        if(account.getPortfolio().containsKey(stock.getName()) && account.getPortfolio().get(stock.getName())>=order.getQuantity()){
            ExecutionStrategy executionStrategy=order.getExecutionStrategy();
            if(executionStrategy.canExecute(order,stock.getPrice())){
                order.getCurrentState().handle(order);
                //  account.getOrders().put(order.getOrderId(),order);
                account.getPortfolio().put(stock.getName(),account.getPortfolio().get(stock.getName())-order.getQuantity());
                if(account.getPortfolio().get(stock.getName())==0){
                    account.getPortfolio().remove(stock.getName());
                }
                account.setBalance(account.getBalance()+(stock.getPrice()* order.getQuantity()));
            }
        }
    }

}
