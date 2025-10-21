package net.titan.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class BookStore implements Store {

    List<Customer> customers = new ArrayList<>();
    int stockQuantity = 0;


    public void addObserver(Customer customer){
        this.customers.add(customer);
    }

    public void removeObserver(Customer customer){
        this.customers.remove(customer);
    }

    @Override
    public void notifyObservers() {
        for (Customer c : customers){
            c.update(stockQuantity);
        }
    }

    @Override
    public void updateStock(int amount) {
         this.stockQuantity += amount;
            notifyObservers();
    }


}
