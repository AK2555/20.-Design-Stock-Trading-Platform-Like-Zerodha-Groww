package org.example.models;

import org.example.observer.StockObservable;
import org.example.observer.StockObserver;

import java.util.ArrayList;
import java.util.List;

public class Stock implements StockObservable {
    private final String name;
    private double price;
    private List<StockObserver> observers;

    public Stock(String name,double price){
        this.name=name;
        this.price=price;
        this.observers=new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public void registerObserver(StockObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(StockObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
         for(StockObserver stockObserver: observers){
             stockObserver.onPriceUpdate(this);
         }
    }
}
