package net.titan.designpatterns.strategy.open;

public class Standard implements Openable {


    @Override
    public void open() {
        System.out.println("Open Standard Door");
    }

    @Override
    public void close() {
        System.out.println("Close Standard Door");
    }
}
