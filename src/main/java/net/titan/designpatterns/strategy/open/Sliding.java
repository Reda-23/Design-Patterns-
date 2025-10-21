package net.titan.designpatterns.strategy.open;

public class Sliding implements Openable{
    @Override
    public void open() {
        System.out.println("Open sliding door");
    }

    @Override
    public void close() {
        System.out.println("Close sliding door");
    }
}
