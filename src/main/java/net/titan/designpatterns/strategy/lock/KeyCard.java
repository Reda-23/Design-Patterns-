package net.titan.designpatterns.strategy.lock;

public class KeyCard implements Lockable {


    @Override
    public void lock() {
        System.out.println("Locking using KeyCard");
    }

    @Override
    public void unlock() {
        System.out.println("Unlocking using KeyCard");
    }
}
