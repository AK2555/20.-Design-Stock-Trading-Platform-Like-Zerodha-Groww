package org.example;

import org.example.command.BuyOrderCommand;
import org.example.command.OrderCommand;
import org.example.command.SellOrderCommand;
import org.example.enums.OrderStatus;
import org.example.enums.OrderType;
import org.example.enums.TransactionType;
import org.example.models.Account;
import org.example.models.Order;
import org.example.models.Stock;
import org.example.models.User;
import org.example.strategy.ExecutionStrategy;
import org.example.strategy.LimitOrderStrategy;
import org.example.strategy.MarketOrderStrategy;

import java.util.*;

public class TradingService {
  //  public TradingService instance;
    Map<String,User> users;
    Map<String, Stock> stocks;
    Map<String,Order> orders;


    public TradingService(){
        this.users=new HashMap<>();
        this.stocks=new LinkedHashMap<>();
        this.orders=new LinkedHashMap<>();
    }

    public void addUser(String userId, int openingCash){
        Account account=new Account(openingCash);
        User user=new User(userId,account);
        users.put(userId,user);

    }

    public int getAccountBalance(String userId){
        if(!users.containsKey(userId)){
            return 0;
        }
        return (int)users.get(userId).getAccount().getBalance();
    }

    public void addStock(String stockName, int stockPrice){
        Stock stock;
        if(stocks.containsKey(stockName)){
            stock=stocks.get(stockName);
            stock.setPrice(stockPrice);
        }else{
            stock=new Stock(stockName,stockPrice);
        }
        stocks.put(stockName,stock);

        stock.notifyObservers();

//        for(Map.Entry<String,Order> me: orders.entrySet()){
//            Order order= me.getValue();
//            if(order.getStatus().equals(OrderStatus.OPEN)){
//                OrderCommand orderCommand;
//                if(order.getTxnType().equals(TransactionType.BUY)){
//                    orderCommand=new BuyOrderCommand(order);
//                }else{
//                    orderCommand=new SellOrderCommand(order);
//                }
//
//                orderCommand.tryOpenExecute();
//            }
//        }

    }

    public List<String> showStocks(){
        List<String> res=new ArrayList<>();
        for(Map.Entry<String,Stock> me: stocks.entrySet()){
            String key=me.getKey();
            Stock stock=me.getValue();
            String str=key+" "+(int)stock.getPrice();
            res.add(str);
        }
        return res;
    }

//    submitOrder(userId, stockName, orderKind, action, qty, limitPrice)
//- orderKind will always be either MARKET or LIMIT
//- action will always be either BUY or SELL
//- this method will should return either of FILLED, OPEN, or REJECTED
//- limitPrice will be used when orderKind == LIMIT
    public String submitOrder(String userId,String stockName,String orderKind,String action,int qty,int limitPrice){
      //public Order(double price,ExecutionStrategy executionStrategy,int quantity,OrderType type,User user,Stock stock,User owner){
        Stock stock=null;
        if(!stocks.containsKey(stockName)){
           stock=new Stock(stockName,0);
        }else{
            stock=stocks.get(stockName);
        }

        User user=users.get(userId);
       // Stock stock=stocks.get(stockName);

        ExecutionStrategy executionStrategy=(orderKind.equals("LIMIT")?new LimitOrderStrategy(TransactionType.valueOf(action)):new MarketOrderStrategy());

        double price=(orderKind.equals("LIMIT")?limitPrice:stock.getPrice());

        Order order=new Order(price,executionStrategy,qty, OrderType.valueOf(orderKind),user,stock,user,TransactionType.valueOf(action));


        OrderCommand orderCommand;
        if(action.equals("BUY")){
            orderCommand=new BuyOrderCommand(order);
        }else{
            orderCommand=new SellOrderCommand(order);
        }

        orderCommand.execute();

        stock.registerObserver(order);

       // orders.put(order.getOrderId(),order);


        if(!stocks.containsKey(stockName)){
            return "REJECTED";
        }
       return String.valueOf(order.getStatus());

    }
   public  List<String> viewStockHoldings(String userId){
        List<String> res=new ArrayList<>();
        if(!users.containsKey(userId)){
            return res;
        }
        User user=users.get(userId);
        Account account=user.getAccount();
        Map<String,Integer> portfolio=account.getPortfolio();
        for(Map.Entry<String,Integer> me: portfolio.entrySet()){
            String key=me.getKey();
            Integer val=me.getValue();
            String str=key+" "+val;
            res.add(str);
        }
        return res;
   }


    public  List<String> viewOrders(String userId){
        List<String> res=new ArrayList<>();
        if(!users.containsKey(userId)){
            return res;
        }
        User user=users.get(userId);
        Account account=user.getAccount();
        Map<String,Order> orders=account.getOrders();

        for(Map.Entry<String,Order> me: orders.entrySet()){
            String key=me.getKey();
            Order val=me.getValue();
            String str= val.getStock().getName()+" "+val.getTxnType()+" "+val.getQuantity()+" "+val.getType()+" "+val.getStatus();
            res.add(str);
        }
        return res;
    }

}
