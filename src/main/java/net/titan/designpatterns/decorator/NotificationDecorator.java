package net.titan.designpatterns.decorator;

public abstract class NotificationDecorator implements Notification {

    Notification notification;

    public NotificationDecorator(Notification notification) {
        this.notification = notification;
    }

    @Override
    public String sendNotification(String message) {
        return notification.sendNotification(message);
    }
}
