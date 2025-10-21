package net.titan.designpatterns.state;

public class OnState implements LightState{

    @Override
    public void toggle(Light light) {
        System.out.println("light is on , turning off...");
        light.setState(new OffState());
        System.out.println("light is off");
    }
}
