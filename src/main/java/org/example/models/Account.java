package org.example.models;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Account {
    private double balance;
    private Map<String,Integer> portfolio;
    private Map<String,Order> orders;

    public Account(double balance){
        this.balance=balance;
        portfolio=new LinkedHashMap<>();
        orders=new LinkedHashMap<>();
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Map<String, Integer> getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Map<String, Integer> portfolio) {
        this.portfolio = portfolio;
    }

    public Map<String, Order> getOrders() {
        return orders;
    }

    public void setOrders(Map<String, Order> orders) {
        this.orders = orders;
    }
}
