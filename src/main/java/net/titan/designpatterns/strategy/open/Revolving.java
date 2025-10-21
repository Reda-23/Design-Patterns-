package net.titan.designpatterns.strategy.open;

public class Revolving implements Openable{
    @Override
    public void open() {
        System.out.println("Open revolving door");
    }

    @Override
    public void close() {
        System.out.println("Close revolving door");
    }
}
