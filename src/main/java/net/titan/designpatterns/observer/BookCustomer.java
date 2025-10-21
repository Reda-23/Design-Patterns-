package net.titan.designpatterns.observer;

public class BookCustomer implements Customer{

    int quantity ;


    @Override
    public void update(int quantity) {
        System.out.println("*************************************");
        this.quantity = quantity;
        System.out.println("###### New Quantity: "+quantity +" ######");
        System.out.println("*************************************");
    }
}
