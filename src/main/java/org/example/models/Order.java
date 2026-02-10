package org.example.models;

import org.example.command.BuyOrderCommand;
import org.example.command.OrderCommand;
import org.example.command.SellOrderCommand;
import org.example.enums.OrderStatus;
import org.example.enums.OrderType;
import org.example.enums.TransactionType;
import org.example.observer.StockObserver;
import org.example.state.OpenState;
import org.example.state.OrderState;
import org.example.strategy.ExecutionStrategy;

import java.util.UUID;

public class Order implements StockObserver {
    private String orderId;
    private double price;
    private ExecutionStrategy executionStrategy;
    private OrderStatus status;
    private int quantity;
    private OrderType type;
    private OrderState currentState;
    private User user;
    private Stock stock;
    private User owner;
    private TransactionType txnType;

    public Order(double price,ExecutionStrategy executionStrategy,int quantity,OrderType type,User user,Stock stock,User owner,TransactionType txnType){
        this.orderId= UUID.randomUUID().toString();
        this.price=price;
        this.executionStrategy=executionStrategy;
        this.status=OrderStatus.OPEN;
        this.quantity=quantity;
        this.type=type;
        this.currentState=new OpenState();
        this.user=user;
        this.stock=stock;
        this.owner=owner;
        this.txnType=txnType;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ExecutionStrategy getExecutionStrategy() {
        return executionStrategy;
    }

    public void setExecutionStrategy(ExecutionStrategy executionStrategy) {
        this.executionStrategy = executionStrategy;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public OrderType getType() {
        return type;
    }

    public void setType(OrderType type) {
        this.type = type;
    }

    public OrderState getCurrentState() {
        return currentState;
    }

    public void setCurrentState(OrderState currentState) {
        this.currentState = currentState;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public TransactionType getTxnType() {
        return txnType;
    }

    public void setTxnType(TransactionType txnType) {
        this.txnType = txnType;
    }

    @Override
    public void onPriceUpdate(Stock stock) {
         if(!status.equals(OrderStatus.OPEN)){
             return;
         }
        OrderCommand command =
                (txnType == TransactionType.BUY)
                        ? new BuyOrderCommand(this)
                        : new SellOrderCommand(this);

         command.tryOpenExecute();
    }
}
