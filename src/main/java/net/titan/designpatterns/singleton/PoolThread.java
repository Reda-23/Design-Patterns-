package net.titan.designpatterns.singleton;

public class PoolThread {

    public static volatile PoolThread instance  ;

    private PoolThread() {
    }

    public static  PoolThread getInstance(){

        if (instance == null){
            synchronized (PoolThread.class){
                if (instance == null) {
                    instance = new PoolThread();
                }
            }
        }
       return instance;
    }
}
