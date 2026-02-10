package org.example.command;

import org.example.models.Account;
import org.example.models.Order;
import org.example.models.Stock;
import org.example.models.User;
import org.example.state.OrderState;
import org.example.strategy.ExecutionStrategy;

public class BuyOrderCommand implements OrderCommand {


    private Order order;

    public BuyOrderCommand(Order order){
        this.order=order;
    }

    @Override
    public void execute() {
        Account account=order.getUser().getAccount();
        Stock stock=order.getStock();

        if(stock.getPrice()!=0) {

            if (account.getBalance() >= (stock.getPrice() * order.getQuantity())) {
                ExecutionStrategy executionStrategy = order.getExecutionStrategy();
                if (executionStrategy.canExecute(order, stock.getPrice())) {
                    account.getPortfolio().put(stock.getName(), account.getPortfolio().getOrDefault(stock.getName(), 0) + order.getQuantity());
                    if (account.getPortfolio().get(stock.getName()) == 0) {
                        account.getPortfolio().remove(stock.getName());
                    }
                    account.setBalance(account.getBalance() - (stock.getPrice() * order.getQuantity()));
                    //  account.getOrders().put(order.getOrderId(),order);
                    order.getCurrentState().handle(order);
                }
            } else {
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

        if(account.getBalance()>= (stock.getPrice()* order.getQuantity())){
            ExecutionStrategy executionStrategy=order.getExecutionStrategy();
            if(executionStrategy.canExecute(order,stock.getPrice())){
                account.getPortfolio().put(stock.getName(),account.getPortfolio().getOrDefault(stock.getName(),0)+order.getQuantity());
                if(account.getPortfolio().get(stock.getName())==0){
                    account.getPortfolio().remove(stock.getName());
                }
                account.setBalance(account.getBalance()-(stock.getPrice()* order.getQuantity()));
                //  account.getOrders().put(order.getOrderId(),order);
                order.getCurrentState().handle(order);
            }
        }
    }
}
