package net.titan.designpatterns.decorator;

public class EmailNotification implements Notification{

    @Override
    public String sendNotification(String message) {
        return "msg sent : "+message ;
    }

}
