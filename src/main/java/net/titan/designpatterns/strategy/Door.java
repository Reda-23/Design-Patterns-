package net.titan.designpatterns.strategy;

import net.titan.designpatterns.strategy.lock.Lockable;
import net.titan.designpatterns.strategy.open.Openable;

public abstract class Door {

    private Openable openBehavior;

    private Lockable lockBehavior;


    public void setOpenBehavior(Openable openBehavior) {
        this.openBehavior = openBehavior;
    }

    public void setLockBehavior(Lockable lockBehavior) {
        this.lockBehavior = lockBehavior;
    }

    public  void performLock(){
        lockBehavior.lock();
    }
    public  void performUnlock(){
        lockBehavior.unlock();
    }
    public  void performOpen(){
        openBehavior.open();
    }
    public  void performClose(){
        openBehavior.close();
    }

}
