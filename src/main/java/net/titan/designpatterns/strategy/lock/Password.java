package net.titan.designpatterns.strategy.lock;

public class Password implements Lockable {


    @Override
    public void lock() {
        System.out.println("Locking using Password");
    }

    @Override
    public void unlock() {
        System.out.println("Unlocking using Password");
    }
}
