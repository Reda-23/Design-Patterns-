package net.titan.designpatterns.observer;

public interface Store {

     void addObserver(Customer customer);
     void removeObserver(Customer customer);
     void notifyObservers();
     void updateStock(int amount);
}
