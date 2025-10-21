package net.titan.designpatterns.decorator;

import java.util.Base64;

public class EncodingDecorator extends NotificationDecorator{



    public EncodingDecorator(Notification notification) {
        super(notification);
    }


    @Override
    public String sendNotification(String message) {
        return encode(super.sendNotification(message));
    }


    public String encode(String message){
        String encoded = Base64.getEncoder().encodeToString(message.getBytes());
        return encoded;
    }


}
